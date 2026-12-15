// la bibliho qui range et retrouve les livres
package fr.esgi.dvf.infrastructure.persistance;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionJpaRepository
        extends JpaRepository<TransactionEntity, Long> {

}

/** ici avec extends JpaRepository spring nous fournit d'office plusieurs méthodes
 * save , save all, findAll, findByid, count ;) KISS méthode
 */

// #20 TICKET  après je vais ajouter la méthode de recherche géo

