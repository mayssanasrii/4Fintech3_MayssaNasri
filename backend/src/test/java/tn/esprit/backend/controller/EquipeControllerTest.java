package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService service;

    @InjectMocks
    EquipeController controller;

    @Test
    void addEquipe() {
        Equipe equipe = new Equipe();
        when(service.addEquipe(equipe)).thenReturn(equipe);
        assertSame(equipe, controller.addEquipe(equipe));
    }

    @Test
    void updateEquipe() {
        Equipe equipe = new Equipe();
        when(service.updateEquipe(equipe)).thenReturn(equipe);
        assertSame(equipe, controller.updateEquipe(equipe));
    }

    @Test
    void deleteEquipe() {
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void getEquipeById() {
        Equipe equipe = new Equipe();
        when(service.getEquipeById(1L)).thenReturn(equipe);
        assertSame(equipe, controller.getEquipeById(1L));
    }

    @Test
    void getAllEquipes() {
        when(service.getAllEquipes()).thenReturn(List.of(new Equipe(), new Equipe()));
        assertEquals(2, controller.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise() {
        when(service.getEquipesByEntreprise(5L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getEquipesByEntreprise(5L).size());
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        when(service.assignEquipeToEntreprise(1L, 5L)).thenReturn(equipe);
        assertSame(equipe, controller.assignEquipeToEntreprise(1L, 5L));
    }

    @Test
    void assignEquipeToProjet() {
        Equipe equipe = new Equipe();
        when(service.assignEquipeToProjet(1L, 7L)).thenReturn(equipe);
        assertSame(equipe, controller.assignEquipeToProjet(1L, 7L));
    }
}
