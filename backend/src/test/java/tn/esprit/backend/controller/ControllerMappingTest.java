package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.*;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.service.*;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ControllerMappingTest {

    @Test
    void entrepriseDtoIsMapped() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        EntrepriseController controller = new EntrepriseController(service);
        EntrepriseDTO dto = new EntrepriseDTO();
        dto.setId(1L);
        dto.setNom("Esprit");
        dto.setAdresse("Tunis");

        controller.addEntreprise(dto);
        controller.updateEntreprise(dto);

        ArgumentCaptor<Entreprise> captor = ArgumentCaptor.forClass(Entreprise.class);
        verify(service).addEntreprise(captor.capture());
        verify(service).updateEntreprise(any(Entreprise.class));
        assertEquals(1L, captor.getValue().getId());
        assertEquals("Esprit", captor.getValue().getNom());
        assertEquals("Tunis", captor.getValue().getAdresse());
    }

    @Test
    void equipeDtoIsMapped() {
        IEquipeService service = mock(IEquipeService.class);
        EquipeController controller = new EquipeController(service);
        RefDTO entreprise = new RefDTO();
        entreprise.setId(2L);
        EquipeDTO dto = new EquipeDTO();
        dto.setId(1L);
        dto.setNom("DevOps");
        dto.setSpecialite("CI");
        dto.setEntreprise(entreprise);

        controller.addEquipe(dto);
        controller.updateEquipe(new EquipeDTO());

        ArgumentCaptor<Equipe> added = ArgumentCaptor.forClass(Equipe.class);
        ArgumentCaptor<Equipe> updated = ArgumentCaptor.forClass(Equipe.class);
        verify(service).addEquipe(added.capture());
        verify(service).updateEquipe(updated.capture());
        assertEquals(1L, added.getValue().getId());
        assertEquals("DevOps", added.getValue().getNom());
        assertEquals("CI", added.getValue().getSpecialite());
        assertEquals(2L, added.getValue().getEntreprise().getId());
        assertNull(updated.getValue().getEntreprise());
    }

    @Test
    void projetDtoIsMapped() {
        IProjetService service = mock(IProjetService.class);
        ProjetController controller = new ProjetController(service);
        ProjetDTO dto = new ProjetDTO();
        dto.setId(1L);
        dto.setSujet("Sonar");

        controller.addProjet(dto);
        controller.updateProjet(dto);

        ArgumentCaptor<Projet> captor = ArgumentCaptor.forClass(Projet.class);
        verify(service).addProjet(captor.capture());
        verify(service).updateProjet(any(Projet.class));
        assertEquals(1L, captor.getValue().getId());
        assertEquals("Sonar", captor.getValue().getSujet());
    }

    @Test
    void projetDetailleDtoIsMapped() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        ProjetDetailleController controller = new ProjetDetailleController(service);
        RefDTO projet = new RefDTO();
        projet.setId(2L);
        ProjetDetailleDTO dto = new ProjetDetailleDTO();
        dto.setId(1L);
        dto.setDescription("API");
        dto.setTechnologie("Spring");
        dto.setCoutProvisoire(100.0);
        dto.setDateDebut(LocalDate.of(2026, 12, 1));
        dto.setProjet(projet);

        controller.addProjetDetaille(dto);
        controller.updateProjetDetaille(new ProjetDetailleDTO());

        ArgumentCaptor<ProjetDetaille> added = ArgumentCaptor.forClass(ProjetDetaille.class);
        ArgumentCaptor<ProjetDetaille> updated = ArgumentCaptor.forClass(ProjetDetaille.class);
        verify(service).addProjetDetaille(added.capture());
        verify(service).updateProjetDetaille(updated.capture());
        assertEquals(1L, added.getValue().getId());
        assertEquals("API", added.getValue().getDescription());
        assertEquals("Spring", added.getValue().getTechnologie());
        assertEquals(100.0, added.getValue().getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 12, 1), added.getValue().getDateDebut());
        assertEquals(2L, added.getValue().getProjet().getId());
        assertNull(updated.getValue().getProjet());
    }
}
