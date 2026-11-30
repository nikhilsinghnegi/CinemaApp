package org.nsnopensource.upload.dtos.response;

import java.util.UUID;

public record UploadResponse(UUID id, String url, long time) {
}
