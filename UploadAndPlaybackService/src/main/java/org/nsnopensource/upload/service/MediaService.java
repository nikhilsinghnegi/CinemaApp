package org.nsnopensource.upload.service;


import lombok.RequiredArgsConstructor;
import org.nsnopensource.upload.dtos.request.UploadRequest;
import org.nsnopensource.upload.dtos.response.UploadResponse;
import org.nsnopensource.upload.entity.Media;
import org.nsnopensource.upload.enums.MediaStatus;
import org.nsnopensource.upload.repository.MediaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;

import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MediaService {

    private final MediaRepository mediaRepository;
    private final S3Presigner presigner;

    @Value("${storage.original-bucket}")
    private String originalBucket;

    public UploadResponse initializeUpload(UploadRequest request) {

        UUID id = UUID.randomUUID();

        String key = "originals/" + id + "/source";

        Media media = new Media();
        media.setId(id);
        media.setTitle(request.title());
        media.setType(request.type());
        media.setContentType(request.contentType());
        media.setOriginalKey(key);
        media.setStatus(MediaStatus.PENDING_UPLOAD);
        media.setCreatedAt(OffsetDateTime.now());

        mediaRepository.save(media);

        PutObjectRequest putRequest = PutObjectRequest.builder()
                        .bucket(originalBucket)
                        .key(key)
                        .contentType(request.contentType())
                        .build();

        PresignedPutObjectRequest presigned =
                presigner.presignPutObject(builder -> builder.signatureDuration(Duration.ofMinutes(15)).putObjectRequest(putRequest));

        return new UploadResponse(id, presigned.url().toString(), 900);
    }

    public void markUploadComplete(String mediaId) {
        Optional<Media> media = mediaRepository.findById(UUID.fromString(mediaId));
        if(media.isEmpty()) {
            throw new RuntimeException();
        } else {
            media.get().setStatus(MediaStatus.QUEUED);
            mediaRepository.save(media.get());
        }
    }
}

