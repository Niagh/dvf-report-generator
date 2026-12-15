// la prise usb comment se connecter Lecontrat
package fr.esgi.dvf.domaine.port.spi;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import java.util.List;

public interface CsvReaderSpi {

    List<TransactionImmobiliere> lireLot(long offset, int taille);
}
// le étier demande une liste de transactions, sans avoir vesoin de savoir comment le fichier est lu;
