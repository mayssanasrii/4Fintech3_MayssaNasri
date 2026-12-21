package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("Esprit");
        entreprise.setAdresse("Tunis");
    }

    @Test
    void addEntreprise() {
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);
        assertEquals("Esprit", entrepriseService.addEntreprise(entreprise).getNom());
    }

    @Test
    void updateEntreprise() {
        entreprise.setAdresse("Ariana");
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);
        assertEquals("Ariana", entrepriseService.updateEntreprise(entreprise).getAdresse());
    }

    @Test
    void getEntrepriseByIdTrouvee() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));
        assertSame(entreprise, entrepriseService.getEntrepriseById(1L));
    }

    @Test
    void getEntrepriseByIdAbsente() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise));
        assertEquals(1, entrepriseService.getAllEntreprises().size());
    }

    @Test
    void deleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }
}
