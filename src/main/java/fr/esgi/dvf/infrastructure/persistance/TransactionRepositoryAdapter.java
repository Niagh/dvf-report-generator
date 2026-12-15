package fr.esgi.dvf.infrastructure.persistance;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import fr.esgi.dvf.domaine.port.spi.TransactionRepositorySpi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor // Lombok constructeur utilisé pour injecter le repo
public class TransactionRepositoryAdapter
        implements TransactionRepositorySpi { //adaptateur respect du contrat SPI

    private final TransactionJpaRepository jpaRepository;

    @Override
    public void enregistrerLot(List<TransactionImmobiliere> transactions) {

        List<TransactionEntity> entites = transactions.stream()
                .map(this::convertir) // trasnforme chaque objet métier en entité JPA
                .toList();

        jpaRepository.saveAll(entites); // enregistre le lot dans la base
    }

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
}