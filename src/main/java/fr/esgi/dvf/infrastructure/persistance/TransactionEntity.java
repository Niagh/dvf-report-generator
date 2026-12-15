// Fiche pour rangement du contenu contenant transactionimmo
package fr.esgi.dvf.infrastructure.persistance;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity // entité persistée en base
@Table(name = "transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity {

    @Id // id unique pour chaque ligne
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id généré automatiqueemnt
    private Long id;

    private String idMutation;
    private LocalDate dateMutation;
    private String natureMutation;
    private BigDecimal valeurFonciere;
    private String typeLocal;
    private Double surfaceBatie;
    private Double surfaceTerrain;
    private String adresse;
    private String codePostal;
    private String commune;
    private Double longitude;
    private Double latitude;
}
// id unique car plusieurs ligne du csv peuvent partager le meme idMutation
// 2 classes pour que notre métier soit independant de notre systeme de stockage ;) hexagonallll