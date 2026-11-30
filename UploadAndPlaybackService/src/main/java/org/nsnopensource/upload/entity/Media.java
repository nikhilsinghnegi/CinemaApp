package org.nsnopensource.upload.entity;


import jakarta.persistence.*;
import lombok.*;
import org.nsnopensource.upload.enums.MediaStatus;
import org.nsnopensource.upload.enums.MediaType;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "media")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Media {

    @Id
    private UUID id;

    private String title;

    @Enumerated(EnumType.STRING)
    private MediaType type;

    @Enumerated(EnumType.STRING)
    private MediaStatus status;

    private String originalKey;

    private String manifestKey;

    private String contentType;

    private OffsetDateTime createdAt;
}
