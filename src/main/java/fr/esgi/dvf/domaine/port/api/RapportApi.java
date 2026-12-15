// guichet ou l'user peut commander un rapport suivre sa commande et recup son doc
package fr.esgi.dvf.domaine.port.api;

import fr.esgi.dvf.domaine.modele.DemandePDF;
import fr.esgi.dvf.domaine.modele.ZoneRecherche;
import java.util.UUID;

public interface RapportApi {

    DemandePDF demanderRapport(ZoneRecherche zone);

    DemandePDF consulterDemande(UUID id);

    byte[] telechargerRapport(UUID id);
}