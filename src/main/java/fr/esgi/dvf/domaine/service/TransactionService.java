// le service verifie que la dmeande est valide et apres il demande au repo de rechercher les transactions.
package fr.esgi.dvf.domaine.service;

import fr.esgi.dvf.domaine.modele.TransactionImmobiliere;
import fr.esgi.dvf.domaine.modele.ZoneRecherche;
import fr.esgi.dvf.domaine.port.api.TransactionApi;
import fr.esgi.dvf.domaine.port.spi.TransactionRepositorySpi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService implements TransactionApi {

    private final TransactionRepositorySpi repository;

    @Override
    public List<TransactionImmobiliere> rechercher(ZoneRecherche zone) {

        if (zone == null || !zone.estValide()) {
            throw new IllegalArgumentException("Zone de recherche invalide");
        }

        return repository.rechercher(zone);
    }
}
// il ne connait toujorus pas H2 hexagonalllll ;)