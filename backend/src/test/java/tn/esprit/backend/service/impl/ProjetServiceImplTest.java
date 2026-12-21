package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    Projet projet;

    @BeforeEach
    void setUp() {
        projet = new Projet();
        projet.setId(1L);
        projet.setSujet("Plateforme e-learning");
    }

    @Test
    void addProjet() {
        when(projetRepository.save(projet)).thenReturn(projet);
        assertEquals("Plateforme e-learning", projetService.addProjet(projet).getSujet());
    }

    @Test
    void updateProjet() {
        projet.setSujet("Application mobile");
        when(projetRepository.save(projet)).thenReturn(projet);
        assertEquals("Application mobile", projetService.updateProjet(projet).getSujet());
    }

    @Test
    void getProjetByIdTrouve() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));
        assertSame(projet, projetService.getProjetById(1L));
    }

    @Test
    void getProjetByIdAbsent() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets() {
        when(projetRepository.findAll()).thenReturn(List.of(projet));
        assertEquals(1, projetService.getAllProjets().size());
    }

    @Test
    void deleteProjet() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }
}
