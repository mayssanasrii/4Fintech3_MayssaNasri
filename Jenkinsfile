pipeline {
    agent any

    tools {
        jdk   'JAVA_HOME'
        maven 'M2_HOME'
    }

    environment {
        TAG           = "${BUILD_NUMBER}"
        SONAR_PROJECT = '4Fintech3_MayssaNasri'
    }

    parameters {
        booleanParam(name: 'PUSH_IMAGE', defaultValue: false,
                     description: 'Publier l image sur Docker Hub (bonne connexion requise)')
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
                        retry(3) {
                            sh '''
                                echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                                docker compose push backend
                            '''
                        }
                    }
                }
            }
        }

        stage('Déploiement (Spring + MySQL + Angular)') {
            steps {
                sh 'docker compose up -d'
                sh 'docker compose ps'
            }
        }
    }

    post {
        always {
            sh 'docker logout || true'
        }
        success {
            echo 'Application : http://192.168.33.10:4200 | API : http://192.168.33.10:8089/entreprise/all'
        }
    }
}
