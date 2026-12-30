pipeline {
    agent any

    tools {
        jdk   'JAVA_HOME'
        maven 'M2_HOME'
    }

    parameters {
        booleanParam(name: 'PUSH_IMAGE', defaultValue: false,
                     description: 'Publier les images sur Docker Hub (bonne connexion requise)')
    }

    environment {
        TAG            = "${BUILD_NUMBER}"
        SONAR_PROJECT  = '4Fintech3_MayssaNasri'
        IMAGE_BACKEND  = 'mayssanasrii/mayssanasri_4fintech3_projetdevops'
        IMAGE_FRONTEND = 'mayssanasrii/mayssanasri_4fintech3_projetdevops-frontend'
        K8S            = 'sudo -u vagrant -H'      // Minikube appartient à l'utilisateur vagrant
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Maven - Clean & Compile') {
            steps {
                dir('backend') {
                    sh 'mvn -B clean compile'
                }
            }
        }

        stage('Tests unitaires + JaCoCo') {
            steps {
                dir('backend') {
                    sh 'mvn -B test'
                }
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'backend/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Démarrer SonarQube') {
            steps {
                sh '''
                    docker start sonarqube || true
                    for i in $(seq 1 60); do
                        curl -s http://localhost:9000/api/system/status | grep -q '"status":"UP"' && exit 0
                        sleep 5
                    done
                    echo "SonarQube n'a pas démarré"; exit 1
                '''
            }
        }

        stage('Analyse SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh """
                            mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                                -Dsonar.projectKey=${SONAR_PROJECT} \
                                -Dsonar.projectName=${SONAR_PROJECT}
                        """
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Libérer la mémoire') {
            steps {
                sh 'docker stop sonarqube || true'
            }
        }

        stage('Maven - Package & Install') {
            steps {
                dir('backend') {
                    sh 'mvn -B install -DskipTests'
                }
                archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true
            }
        }

        stage('Docker - Build') {
            steps {
                sh 'docker compose build'
                sh 'docker images | grep mayssanasri_4fintech3_projetdevops'
            }
        }

        stage('Docker - Push Docker Hub') {
            when { expression { params.PUSH_IMAGE } }
            steps {
                catchError(buildResult: 'UNSTABLE', stageResult: 'UNSTABLE') {
                    withCredentials([usernamePassword(credentialsId: 'dockerhub',
                                     usernameVariable: 'DH_USER',
                                     passwordVariable: 'DH_PASS')]) {
                        timeout(time: 20, unit: 'MINUTES') {
                            retry(3) {
                                sh '''
                                    echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                                    docker compose push backend frontend
                                '''
                            }
                        }
                    }
                }
            }
        }

        stage('Kubernetes - Démarrer Minikube') {
            steps {
                sh '$K8S minikube status > /dev/null 2>&1 || $K8S minikube start'
            }
        }

        stage('Kubernetes - Charger les images') {
            steps {
                sh '''
                    $K8S minikube image load ${IMAGE_BACKEND}:${TAG}
                    $K8S minikube image load ${IMAGE_FRONTEND}:${TAG}
                '''
            }
        }

        stage('Kubernetes - Déploiement (Spring + MySQL + Angular)') {
            steps {
                sh '''
                    cat k8s/*.yaml | $K8S kubectl apply -f -
                    $K8S kubectl -n devops set image deployment/backend  backend=${IMAGE_BACKEND}:${TAG}
                    $K8S kubectl -n devops set image deployment/frontend frontend=${IMAGE_FRONTEND}:${TAG}
                    $K8S kubectl -n devops rollout status deployment/mysql    --timeout=300s
                    $K8S kubectl -n devops rollout status deployment/backend  --timeout=600s
                    $K8S kubectl -n devops rollout status deployment/frontend --timeout=300s
                    $K8S kubectl -n devops get pods,svc
                '''
            }
        }

        stage('Exposer l\'application') {
            steps {
                sh '''
                    export JENKINS_NODE_COOKIE=dontKillMe BUILD_ID=dontKillMe
                    if ! ss -ltn | grep -q ':30080 '; then
                        nohup ${K8S} kubectl port-forward --address 0.0.0.0 -n devops svc/frontend-service 30080:80 > /tmp/pf-front.log 2>&1 &
                    fi
                    if ! ss -ltn | grep -q ':30081 '; then
                        nohup ${K8S} kubectl port-forward --address 0.0.0.0 -n devops svc/backend 30081:8080 > /tmp/pf-back.log 2>&1 &
                    fi
                    sleep 5
                    curl -s -o /dev/null -w "Frontend : HTTP %{http_code}\\n" http://localhost:30080/ || true
                    curl -s -o /dev/null -w "API      : HTTP %{http_code}\\n" http://localhost:30081/entreprise/all || true
                '''
            }
        }

        stage('Démarrer le monitoring') {
            steps {
                sh 'docker compose -p monitoring -f monitoring/docker-compose.yml up -d'
            }
        }
    }

    post {
        always {
            sh 'docker logout || true'
        }
        success {
            echo 'Déployé sur Kubernetes (namespace devops). Application : http://192.168.33.10:30080 – API : http://192.168.33.10:30081/entreprise/all – Grafana : http://192.168.33.10:3000'
        }
    }
}
