
//le moyen d'enregistre les transactions lues dans H2
package fr.esgi.dvf.domaine.port.spi;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import java.util.List;

public interface TransactionRepositorySpi {

    void enregistrerLot(List<TransactionImmobiliere> transactions);
}
// ajout de methode recherche() TICKET recherche gééographique