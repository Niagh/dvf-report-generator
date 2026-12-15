package fr.esgi.dvf.domaine.service;

import fr.esgi.dvf.domaine.modele.DemandePDF;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class FileAttenteRapports {

    private final BlockingQueue<DemandePDF> file =
            new LinkedBlockingQueue<>();

    public void ajouter(DemandePDF demande) {
        file.add(demande);
    }

    public DemandePDF retirer() throws InterruptedException {
        return file.take();
    }
}
// principe FIFO