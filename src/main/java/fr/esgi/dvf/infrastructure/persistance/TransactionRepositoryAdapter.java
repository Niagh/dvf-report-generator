package fr.esgi.dvf.infrastructure.persistance;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import fr.esgi.dvf.domaine.modele.ZoneRecherche;
import fr.esgi.dvf.domaine.port.spi.TransactionRepositorySpi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor // Lombok constructeur utilisé pour injecter le repo
public class TransactionRepositoryAdapter
        implements TransactionRepositorySpi { //adaptateur respect du contrat SPI

    private final TransactionJpaRepository jpaRepository;

    private static final double RAYON_TERRE = 6371000;

    // enregistrer les transactions
    @Override
    public void enregistrerLot(List<TransactionImmobiliere> transactions) {

        List<TransactionEntity> entites = transactions.stream()
                .map(this::convertir) // trasnforme chaque objet métier en entité JPA
                .toList();

        jpaRepository.saveAll(entites); // enregistre le lot dans la base
    }

    //rechercher géographique
    @Override
    public List<TransactionImmobiliere> rechercher(ZoneRecherche zone) {

        double lat = zone.getLatitude();
        double lon = zone.getLongitude();
        double rayon = zone.getRayonMetres();

        double angle = rayon / RAYON_TERRE;
        double deltaLat = Math.toDegrees(angle);

        double latMin = Math.max(-90, lat - deltaLat);
        double latMax = Math.min(90, lat + deltaLat);

        double lonMin = -180;
        double lonMax = 180;

        if (latMin > -90 && latMax < 90) {
            double deltaLon = Math.toDegrees(Math.asin(
                    Math.min(1, Math.sin(angle)
                            / Math.cos(Math.toRadians(lat)))));

            if (lon - deltaLon >= -180
                    && lon + deltaLon <= 180) {
                lonMin = lon - deltaLon;
                lonMax = lon + deltaLon;
            }
        }

        return jpaRepository.rechercherCandidats(
                        latMin, latMax, lonMin, lonMax)
                .stream()
                .filter(t -> distance(
                        lat, lon,
                        t.getLatitude(),
                        t.getLongitude()) <= rayon)
                .map(this::versModele) // transformer l'entité JPA en modele métier
                .toList();
    }
// CALCULER LA DISTANCE EN M
    private double distance(double lat1, double lon1,
                            double lat2, double lon2) {

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.pow(Math.sin(dLon / 2), 2);

        return 2 * RAYON_TERRE
                * Math.asin(Math.sqrt(Math.min(1, a)));
    }
    // transformer le modele métier en entité JPA
    private TransactionEntity convertir(TransactionImmobiliere t) {

        return new TransactionEntity(
                null, // id technique sera généré d'office
                t.getIdMutation(),
                t.getDateMutation(),
                t.getNatureMutation(),
                t.getValeurFonciere(),
                t.getTypeLocal(),
                t.getSurfaceBatie(),
                t.getSurfaceTerrain(),
                t.getAdresse(),
                t.getCodePostal(),
                t.getCommune(),
                t.getLongitude(),
                t.getLatitude()
        );
    }
    private TransactionImmobiliere versModele(TransactionEntity t) {
        return new TransactionImmobiliere(
                t.getIdMutation(),
                t.getDateMutation(),
                t.getNatureMutation(),
                t.getValeurFonciere(),
                t.getTypeLocal(),
                t.getSurfaceBatie(),
                t.getSurfaceTerrain(),
                t.getAdresse(),
                t.getCodePostal(),
                t.getCommune(),
                t.getLongitude(),
                t.getLatitude()
        );
    }
}