package fr.esgi.dvf.application.controller;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import fr.esgi.dvf.domaine.modele.ZoneRecherche;
import fr.esgi.dvf.domaine.port.api.TransactionApi;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController // retourne les données au format JSON
@RequestMapping("/api/transactions") // definit l'adresse de notre api
@RequiredArgsConstructor
public class TransactionRestController {

    private final TransactionApi transactionApi;

    @GetMapping // autorise la consultation des données
    public List<TransactionImmobiliere> rechercher(
            @RequestParam double latitude, // recup les parametres transmis dans l'url
            @RequestParam double longitude,
            @RequestParam double rayon) {

        ZoneRecherche zone = new ZoneRecherche(
                latitude, longitude, rayon);

        if (!zone.estValide()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Zone de recherche invalide");
        }

        return transactionApi.rechercher(zone);
    }
}