// guichet auqule le user pourra demander des recherche

package fr.esgi.dvf.domaine.port.api;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import fr.esgi.dvf.domaine.modele.ZoneRecherche;
import java.util.List;

public interface TransactionApi {

    List<TransactionImmobiliere> rechercher(ZoneRecherche zone);
}