//
package fr.esgi.dvf.domaine.modele;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor; // vide constructeur
import lombok.AllArgsConstructor; //  constructerus avec mes attributs

import java.math.BigDecimal; // pour pas être imprécis
import java.time.LocalDate; // date sans heure

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionImmobiliere {

    // les attributs de mon diagramme de classes ET on met private pour l'encapuslatation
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
    private Double longitude; // Double ici c'est pour gérerr les NaN
    private Double latitude;
}

// indépendant la persistance donc pas de connaissance de H2 ni de CSV

