package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService service;

    @InjectMocks
    EntrepriseController controller;

    @Test
    void addEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(service.addEntreprise(entreprise)).thenReturn(entreprise);
        assertSame(entreprise, controller.addEntreprise(entreprise));
    }

    @Test
    void updateEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(service.updateEntreprise(entreprise)).thenReturn(entreprise);
        assertSame(entreprise, controller.updateEntreprise(entreprise));
    }

    @Test
    void deleteEntreprise() {
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById() {
        Entreprise entreprise = new Entreprise();
        when(service.getEntrepriseById(1L)).thenReturn(entreprise);
        assertSame(entreprise, controller.getEntrepriseById(1L));
    }

    @Test
    void getAllEntreprises() {
        when(service.getAllEntreprises()).thenReturn(List.of(new Entreprise(), new Entreprise()));
        assertEquals(2, controller.getAllEntreprises().size());
    }
}
