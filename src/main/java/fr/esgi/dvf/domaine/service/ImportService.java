// le chef d'equipe il demande pour traduire le csv et et lire les données et de les ranger après
package fr.esgi.dvf.domaine.service;

import fr.esgi.dvf.domaine.port.api.ImportApi;
import fr.esgi.dvf.domaine.port.spi.CsvReaderSpi;
import fr.esgi.dvf.domaine.port.spi.TransactionRepositorySpi;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ImportService implements ImportApi {

    private final CsvReaderSpi csvReader; // recup les données du csv
    private final TransactionRepositorySpi repository; // enregistre les données dans H2

    private long offset = 0; // memo de notre position dans le fichier
    private static final int TAILLE_LOT = 100000; // limite chaque import à 100 000 lignes
    private boolean finFichier = false; // arrete les imports quand csv est epéuisé

    @Override
    public synchronized void importerLotSuivant() { // empeche deux appels en meme tps de modifier offset

        if (finFichier) {
            return;
        }

        var transactions = csvReader.lireLot(offset, TAILLE_LOT);

        if (transactions.isEmpty()) {
            finFichier = true;
            log.info("Fin du fichier CSV");
            return;
        }

        repository.enregistrerLot(transactions);

        offset += transactions.size();

        log.info("Import termine : {} lignes au total", offset);

        if (transactions.size() < TAILLE_LOT) {
            finFichier = true;
        }
    }
}