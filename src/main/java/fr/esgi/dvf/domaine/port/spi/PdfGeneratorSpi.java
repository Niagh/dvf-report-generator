package fr.esgi.dvf.domaine.port.spi;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import java.util.List;

public interface PdfGeneratorSpi {

    byte[] generer(List<TransactionImmobiliere> transactions);
}