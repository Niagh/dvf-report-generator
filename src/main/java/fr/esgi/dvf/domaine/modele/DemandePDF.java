// TICKET DE COMMANDE
package fr.esgi.dvf.domaine.modele;

import lombok.Getter;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class DemandePDF {

    private final UUID id = UUID.randomUUID(); // id unique de chaque demande
    private final LocalDateTime dateDemande = LocalDateTime.now();
    private final ZoneRecherche zone;

    private volatile StatutDemande statut = StatutDemande.EN_ATTENTE; // PERMET AUX DIFF THREADS DE VOIR LES CHANGMENTS DE STATUT
    private String cleStockage;

    public DemandePDF(ZoneRecherche zone) {
        this.zone = zone; // les coordonnées et le rayon demandés
    }

    public void demarrer() {
        statut = StatutDemande.EN_COURS; // l'avancement de la demande
    }

    public void terminer(String cleStockage) {
        this.cleStockage = cleStockage; // permet de retrouver le pdf dans miniO
        statut = StatutDemande.TERMINEE;
    }

    public void echouer() {
        statut = StatutDemande.EN_ERREUR;
    }
}