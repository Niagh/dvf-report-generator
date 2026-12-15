// notre armoire chaque pdf est un dossier et son uuid est son numéro de rangement
package fr.esgi.dvf.infrastructure.stockage;

import fr.esgi.dvf.domaine.port.spi.RapportStorageSpi;
import io.minio.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;

@Component
public class RapportStorageAdapter implements RapportStorageSpi {

    private final MinioClient minioClient;
    private final String bucketName;

    public RapportStorageAdapter(
            @Value("${s3.endpoint}") String endpoint, // récupere les parametres de configuration
            @Value("${s3.access-key}") String accessKey,
            @Value("${s3.secret-key}") String secretKey,
            @Value("${s3.bucket}") String bucketName) {

        this.minioClient = MinioClient.builder()
                .endpoint(endpoint)
                .credentials(accessKey, secretKey)
                .build();

        this.bucketName = bucketName;
    }

    @Override
    public void stocker(String cle, byte[] contenu) {

        try {
            boolean existe = minioClient.bucketExists( // verfiie si le bucket existe
                    BucketExistsArgs.builder()
                            .bucket(bucketName)
                            .build());

            if (!existe) {
                minioClient.makeBucket( // crée le bucket si necessaire
                        MakeBucketArgs.builder()
                                .bucket(bucketName)
                                .build());
            }

            try (var flux = new ByteArrayInputStream(contenu)) {

                minioClient.putObject( // dépose le pdf dans le bucket
                        PutObjectArgs.builder()
                                .bucket(bucketName)
                                .object(cle)
                                .stream(flux, contenu.length, -1)
                                .contentType("application/pdf")
                                .build());
            }

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Erreur de stockage du PDF", e);
        }
    }

    @Override
    public byte[] recuperer(String cle) {

        try (var flux = minioClient.getObject( // recup le pdf
                GetObjectArgs.builder()
                        .bucket(bucketName)
                        .object(cle)
                        .build())) {

            return flux.readAllBytes();

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Erreur de recuperation du PDF", e);
        }
    }
}