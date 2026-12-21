package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService service;

    @InjectMocks
    ProjetController controller;

    @Test
    void addProjet() {
        Projet projet = new Projet();
        when(service.addProjet(projet)).thenReturn(projet);
        assertSame(projet, controller.addProjet(projet));
    }

    @Test
    void updateProjet() {
        Projet projet = new Projet();
        when(service.updateProjet(projet)).thenReturn(projet);
        assertSame(projet, controller.updateProjet(projet));
    }

    @Test
    void deleteProjet() {
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }

    @Test
    void getProjetById() {
        Projet projet = new Projet();
        when(service.getProjetById(1L)).thenReturn(projet);
        assertSame(projet, controller.getProjetById(1L));
    }

    @Test
    void getAllProjets() {
        when(service.getAllProjets()).thenReturn(List.of(new Projet(), new Projet()));
        assertEquals(2, controller.getAllProjets().size());
    }
}
