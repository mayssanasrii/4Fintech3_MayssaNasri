package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    ProjetDetaille projetDetaille;

    @BeforeEach
    void setUp() {
        projetDetaille = new ProjetDetaille();
        projetDetaille.setId(1L);
        projetDetaille.setDescription("API REST");
        projetDetaille.setTechnologie("Spring Boot");
        projetDetaille.setCoutProvisoire(15000.0);
        projetDetaille.setDateDebut(LocalDate.of(2026, 1, 15));
    }

    @Test
    void addProjetDetaille() {
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);
        assertEquals("Spring Boot", projetDetailleService.addProjetDetaille(projetDetaille).getTechnologie());
    }

    @Test
    void updateProjetDetaille() {
        projetDetaille.setCoutProvisoire(20000.0);
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);
        assertEquals(20000.0, projetDetailleService.updateProjetDetaille(projetDetaille).getCoutProvisoire());
    }

    @Test
    void getProjetDetailleById() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        assertSame(projetDetaille, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleByIdAbsent() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(projetDetaille));
        assertEquals(1, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(projetDetailleRepository.findByProjetId(3L)).thenReturn(List.of(projetDetaille));
        assertEquals(1, projetDetailleService.getProjetDetaillesByProjet(3L).size());
    }

    @Test
    void deleteProjetDetaille() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void assignProjetDetailleToProjet() {
        Projet projet = new Projet();
        projet.setId(3L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(projetDetaille));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(projetDetaille)).thenReturn(projetDetaille);

        ProjetDetaille resultat = projetDetailleService.assignProjetDetailleToProjet(1L, 3L);

        assertSame(projet, resultat.getProjet());
    }
}
