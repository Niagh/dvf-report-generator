// c'est le chef d'equipe il ne fait pas tout lui meme il distribue le travail aux specialistes
package fr.esgi.dvf.domaine.service;

import fr.esgi.dvf.domaine.modele.*;
import fr.esgi.dvf.domaine.port.api.*;
import fr.esgi.dvf.domaine.port.spi.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap; // permet aux diff threads d'acceder aux demandes

@Service
@RequiredArgsConstructor
@Slf4j
public class RapportService implements RapportApi {

    private final TransactionApi transactionApi;
    private final PdfGeneratorSpi pdfGenerator;
    private final RapportStorageSpi storage;
    private final FileAttenteRapports fileAttente;

    private final Map<UUID, DemandePDF> demandes =
            new ConcurrentHashMap<>();

    @Override
    public DemandePDF demanderRapport(ZoneRecherche zone) { // cree une demande et al place dans al file

        if (zone == null || !zone.estValide()) {
            throw new IllegalArgumentException("Zone invalide");
        }

        DemandePDF demande = new DemandePDF(zone);

        demandes.put(demande.getId(), demande);
        fileAttente.ajouter(demande);

        return demande;
    }

    @Override
    public DemandePDF consulterDemande(UUID id) { // retrouve son statut

        DemandePDF demande = demandes.get(id);

        if (demande == null) {
            throw new NoSuchElementException("Demande inconnue");
        }

        return demande;
    }

    @Override
    public byte[] telechargerRapport(UUID id) { // recup le pdf terminé

        DemandePDF demande = consulterDemande(id);

        if (demande.getStatut() != StatutDemande.TERMINEE) {
            throw new IllegalStateException("Rapport non disponible");
        }

        return storage.recuperer(demande.getCleStockage());
    }

    public void traiterProchaineDemande() // recherche genere et stocke le pdf
            throws InterruptedException {

        DemandePDF demande = fileAttente.retirer();

        demande.demarrer();

        try {
            var transactions =
                    transactionApi.rechercher(demande.getZone());

            byte[] pdf = pdfGenerator.generer(transactions);

            String cle = demande.getId() + ".pdf";

            storage.stocker(cle, pdf);

            demande.terminer(cle);

            log.info("Rapport termine : {}", demande.getId());

        } catch (Exception e) {
            demande.echouer();
            log.error("Erreur de generation du rapport", e);
        }
    }
}