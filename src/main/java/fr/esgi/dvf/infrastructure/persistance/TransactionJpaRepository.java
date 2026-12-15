// la bibliho qui range et retrouve les livres
package fr.esgi.dvf.infrastructure.persistance;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TransactionJpaRepository
        extends JpaRepository<TransactionEntity, Long> {

    @Query("""
        SELECT t FROM TransactionEntity t
        WHERE t.latitude BETWEEN :latMin AND :latMax
        AND t.longitude BETWEEN :lonMin AND :lonMax
        """)
    List<TransactionEntity> rechercherCandidats(
            @Param("latMin") double latMin,
            @Param("latMax") double latMax,
            @Param("lonMin") double lonMin,
            @Param("lonMax") double lonMax
    ); // requete selctionne uniquement les transactions situées dans un rectangle geo premier tamis

}

/** ici avec extends JpaRepository spring nous fournit d'office plusieurs méthodes
 * save , save all, findAll, findByid, count ;) KISS méthode
 */

// #20 TICKET  après je vais ajouter la méthode de recherche géo

