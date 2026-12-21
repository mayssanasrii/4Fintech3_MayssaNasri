package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    Equipe equipe;

    @BeforeEach
    void setUp() {
        equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Equipe Alpha");
        equipe.setSpecialite("Backend");
        equipe.setProjets(new ArrayList<>());
    }

    @Test
    void addEquipe() {
        when(equipeRepository.save(equipe)).thenReturn(equipe);
        assertEquals("Equipe Alpha", equipeService.addEquipe(equipe).getNom());
    }

    @Test
    void updateEquipe() {
        equipe.setSpecialite("Frontend");
        when(equipeRepository.save(equipe)).thenReturn(equipe);
        assertEquals("Frontend", equipeService.updateEquipe(equipe).getSpecialite());
    }

    @Test
    void getEquipeById() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        assertSame(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void getEquipeByIdAbsente() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getAllEquipes() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));
        assertEquals(1, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe));
        assertEquals(1, equipeService.getEquipesByEntreprise(5L).size());
    }

    @Test
    void deleteEquipe() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void assignEquipeToEntreprise() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(5L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = equipeService.assignEquipeToEntreprise(1L, 5L);

        assertSame(entreprise, resultat.getEntreprise());
    }

    @Test
    void assignEquipeToProjet() {
        Projet projet = new Projet();
        projet.setId(7L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = equipeService.assignEquipeToProjet(1L, 7L);

        assertTrue(resultat.getProjets().contains(projet));
    }
}
