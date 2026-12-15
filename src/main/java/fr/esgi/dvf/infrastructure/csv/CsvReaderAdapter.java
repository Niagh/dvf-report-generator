// Celui qui execute le travail
package fr.esgi.dvf.infrastructure.csv;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import fr.esgi.dvf.domaine.port.spi.CsvReaderSpi;
import org.apache.commons.csv.*;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Component
public class CsvReaderAdapter implements CsvReaderSpi {

    private final Path cheminFichier = Path.of("data/dvf.csv");

    @Override
    public List<TransactionImmobiliere> lireLot(long offset, int taille) {

        List<TransactionImmobiliere> transactions = new ArrayList<>();

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (var reader = Files.newBufferedReader(cheminFichier);
             var parser = format.parse(reader)) {

            var iterator = parser.iterator();

            // Ignorer les lignes deja importees
            for (long i = 0; i < offset && iterator.hasNext(); i++) {
                iterator.next();
            }

            // Lire uniquement le lot demande
            while (iterator.hasNext() && transactions.size() < taille) {
                transactions.add(convertir(iterator.next()));
            }

        } catch (IOException e) {
            throw new IllegalStateException("Erreur de lecture du CSV", e);
        }

        return transactions;
    }

    private TransactionImmobiliere convertir(CSVRecord ligne) {

        String adresse = String.join(" ",
                        ligne.get("adresse_numero"),
                        ligne.get("adresse_suffixe"),
                        ligne.get("adresse_nom_voie"))
                .strip().replaceAll("\\s+", " ");

        return new TransactionImmobiliere(
                ligne.get("id_mutation"),
                LocalDate.parse(ligne.get("date_mutation")),
                ligne.get("nature_mutation"),
                decimal(ligne.get("valeur_fonciere")),
                ligne.get("type_local"),
                nombre(ligne.get("surface_reelle_bati")),
                nombre(ligne.get("surface_terrain")),
                adresse,
                ligne.get("code_postal"),
                ligne.get("nom_commune"),
                nombre(ligne.get("longitude")),
                nombre(ligne.get("latitude"))
        );
    }

    private Double nombre(String valeur) {
        return valeur.isBlank() ? null : Double.valueOf(valeur);
    }

    private BigDecimal decimal(String valeur) {
        return valeur.isBlank() ? null : new BigDecimal(valeur);
    }
}