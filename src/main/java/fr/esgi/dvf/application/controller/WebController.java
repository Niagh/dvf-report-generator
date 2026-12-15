package fr.esgi.dvf.application.controller;

import fr.esgi.dvf.domaine.modele.*;
import fr.esgi.dvf.domaine.port.api.RapportApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;
import java.util.NoSuchElementException;

@Controller
@RequiredArgsConstructor
public class WebController {

    private final RapportApi rapportApi;

    @GetMapping("/")
    public String afficherFormulaire() {
        return "index";
    }

    @PostMapping("/rapports")
    public String soumettreDemande(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam double rayon,
            Model model) {

        ZoneRecherche zone = new ZoneRecherche(
                latitude, longitude, rayon);

        if (!zone.estValide()) {
            model.addAttribute("erreur", "Zone invalide");
            return "index";
        }

        DemandePDF demande = rapportApi.demanderRapport(zone);

        return "redirect:/rapports/" + demande.getId();
    }

    @GetMapping("/rapports/{id}")
    public String consulterDemande(
            @PathVariable UUID id, Model model) {

        model.addAttribute("demande", trouverDemande(id));

        return "suivi";
    }

    @GetMapping("/rapports/{id}/telecharger")
    public ResponseEntity<byte[]> telechargerRapport(
            @PathVariable UUID id) {

        DemandePDF demande = trouverDemande(id);

        if (demande.getStatut() != StatutDemande.TERMINEE) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Rapport non disponible");
        }

        byte[] pdf = rapportApi.telechargerRapport(id);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=rapport-dvf-" + id + ".pdf")
                .body(pdf);
    }

    private DemandePDF trouverDemande(UUID id) {
        try {
            return rapportApi.consulterDemande(id);
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}

// contrairement a rescontroller et controller nous permet ici de retourner les pages html