
//le moyen d'enregistre les transactions lues dans H2
package fr.esgi.dvf.domaine.port.spi;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import fr.esgi.dvf.domaine.modele.ZoneRecherche;
import java.util.List;

public interface TransactionRepositorySpi {

    void enregistrerLot(List<TransactionImmobiliere> transactions);
    List<TransactionImmobiliere> rechercher(ZoneRecherche zone); // avant notre biblihothequaire savait uniquement ranger les livres et la il doit les retoruver


}
// ajout de methode recherche() TICKET recherche gééographique fait ;)