// imprimante virtuelle
package fr.esgi.dvf.infrastructure.pdf;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import fr.esgi.dvf.domaine.port.spi.PdfGeneratorSpi;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.*;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.*;

@Component
public class PdfGeneratorAdapter implements PdfGeneratorSpi {

    @Override
    public byte[] generer(List<TransactionImmobiliere> transactions) {

        try (PDDocument document = new PDDocument(); // cree le doc
             ByteArrayOutputStream sortie = new ByteArrayOutputStream()) {// conserve le pdf en memoire

            var font = new PDType1Font(
                    Standard14Fonts.FontName.COURIER);

            List<String> lignes = new ArrayList<>();

            lignes.add("Nombre de lignes DVF : " + transactions.size());
            lignes.add("");

            if (transactions.isEmpty()) {
                lignes.add("Aucune transaction dans cette zone.");
            }

            for (var t : transactions) {

                lignes.add("Mutation : " + t.getIdMutation()
                        + " | Date : " + t.getDateMutation());

                lignes.add("Adresse : " + t.getAdresse()
                        + " " + t.getCodePostal()
                        + " " + t.getCommune());

                lignes.add("Type : " + t.getTypeLocal()
                        + " | Valeur : "
                        + (t.getValeurFonciere() == null
                        ? "Non renseignee"
                        : t.getValeurFonciere() + " EUR"));

                lignes.add("Surface batie : " + t.getSurfaceBatie()
                        + " m2 | Terrain : "
                        + t.getSurfaceTerrain() + " m2");

                lignes.add("----------------------------------------");
            }

            List<String> texte = new ArrayList<>();

            for (String ligne : lignes) {
                ligne = ligne.replaceAll("[\\p{Cntrl}]", " ");

                if (ligne.isEmpty()) {
                    texte.add("");
                }

                for (int i = 0; i < ligne.length(); i += 85) {
                    texte.add(ligne.substring(i,
                            Math.min(i + 85, ligne.length())));
                }
            }

            // Creation des pages
            for (int i = 0; i < texte.size(); i += 45) {

                PDPage page = new PDPage(PDRectangle.A4);
                document.addPage(page);

                try (PDPageContentStream contenu = // ecrit le contenu sur la page
                             new PDPageContentStream(document, page)) {

                    contenu.beginText();
                    contenu.setFont(font, 10);
                    contenu.setLeading(15);
                    contenu.newLineAtOffset(40, 800);

                    contenu.showText("RAPPORT IMMOBILIER DVF");
                    contenu.newLine();
                    contenu.showText("Source : data.gouv.fr");
                    contenu.newLine();
                    contenu.newLine();

                    for (int j = i; // parcourt les transactions
                         j < Math.min(i + 45, texte.size()); j++) {

                        contenu.showText(texte.get(j));
                        contenu.newLine();
                    }

                    contenu.endText();
                }
            }

            document.save(sortie);
            return sortie.toByteArray(); // retourne le fichier généré

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Erreur de generation du PDF", e);
        }
    }
}