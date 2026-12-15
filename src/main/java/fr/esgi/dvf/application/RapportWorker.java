package fr.esgi.dvf.application.worker;

import fr.esgi.dvf.domaine.service.RapportService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.concurrent.*;

@Component
@RequiredArgsConstructor
public class RapportWorker {

    private final RapportService rapportService;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor(); // crée un seul thread de traitement

    @PostConstruct
    public void demarrer() {
        executor.submit(this::traiterEnContinu);
    }

    private void traiterEnContinu() {

        while (!Thread.currentThread().isInterrupted()) {
            try {
                rapportService.traiterProchaineDemande();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    @PreDestroy
    public void arreter() {
        executor.shutdownNow();
    }
}