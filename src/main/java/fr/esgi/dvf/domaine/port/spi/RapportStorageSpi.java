//contrat d'un coffre fort on peut deposer un doc et le recup gràce à sa clé
//le metier ne connait aps encore minIO
package fr.esgi.dvf.domaine.port.spi;

public interface RapportStorageSpi {

    void stocker(String cle, byte[] contenu);

    byte[] recuperer(String cle);
}