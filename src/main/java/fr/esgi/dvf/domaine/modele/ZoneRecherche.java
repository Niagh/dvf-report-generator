// c'est un compas
package fr.esgi.dvf.domaine.modele;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ZoneRecherche {

    private double latitude;
    private double longitude;
    private double rayonMetres;

    public boolean estValide() {
        return latitude >= -90 && latitude <= 90 // nord au sud
                && longitude >= -180 && longitude <= 180 // position est à l'ouest
                && Double.isFinite(rayonMetres)// distance autour du point
                && rayonMetres > 0; // valide els coordonnées et le rayon
    }
}