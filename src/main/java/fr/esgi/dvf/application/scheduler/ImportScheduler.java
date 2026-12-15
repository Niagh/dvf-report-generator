// c'est un ping ping il declenche le travail au demarrage avec 5 min d'intervalle après la fin de chaque import
package fr.esgi.dvf.application.scheduler;

import fr.esgi.dvf.domaine.port.api.ImportApi;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ImportScheduler {

    private final ImportApi importApi;

    @Scheduled(initialDelay = 0, fixedDelay = 300000)
    public void importerPeriodiquement() {
        importApi.importerLotSuivant();
    }
}