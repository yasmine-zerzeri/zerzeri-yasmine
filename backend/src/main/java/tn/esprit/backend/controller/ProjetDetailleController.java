package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin("${app.cors.allowed-origin:http://localhost:4200}")
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(@RequestBody ProjetDetailleDTO projetDetailleDTO) {
        return projetDetailleService.addProjetDetaille(toEntity(projetDetailleDTO));
    }

    @PutMapping("/update")
    public ProjetDetaille updateProjetDetaille(@RequestBody ProjetDetailleDTO projetDetailleDTO) {
        return projetDetailleService.updateProjetDetaille(toEntity(projetDetailleDTO));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }

    private ProjetDetaille toEntity(ProjetDetailleDTO dto) {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setId(dto.getId());
        projetDetaille.setDescription(dto.getDescription());
        projetDetaille.setTechnologie(dto.getTechnologie());
        projetDetaille.setCoutProvisoire(dto.getCoutProvisoire());
        projetDetaille.setDateDebut(dto.getDateDebut());
        if (dto.getProjet() != null) {
            Projet projet = new Projet();
            projet.setId(dto.getProjet().getId());
            projetDetaille.setProjet(projet);
        }
        return projetDetaille;
    }
}
