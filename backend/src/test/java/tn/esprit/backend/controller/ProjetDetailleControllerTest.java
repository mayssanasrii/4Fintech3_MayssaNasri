package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService service;

    @InjectMocks
    ProjetDetailleController controller;

    @Test
    void addProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(service.addProjetDetaille(projetDetaille)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.addProjetDetaille(projetDetaille));
    }

    @Test
    void updateProjetDetaille() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(service.updateProjetDetaille(projetDetaille)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.updateProjetDetaille(projetDetaille));
    }

    @Test
    void deleteProjetDetaille() {
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleById() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(service.getProjetDetailleById(1L)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetailles() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille(), new ProjetDetaille()));
        assertEquals(2, controller.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet() {
        when(service.getProjetDetaillesByProjet(3L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getProjetDetaillesByProjet(3L).size());
    }

    @Test
    void assignProjetDetailleToProjet() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        when(service.assignProjetDetailleToProjet(1L, 3L)).thenReturn(projetDetaille);
        assertSame(projetDetaille, controller.assignProjetDetailleToProjet(1L, 3L));
    }
}
