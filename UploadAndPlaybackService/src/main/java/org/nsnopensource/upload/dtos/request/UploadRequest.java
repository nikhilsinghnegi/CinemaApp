package org.nsnopensource.upload.dtos.request;

import org.nsnopensource.upload.enums.MediaType;

public record UploadRequest(String title, MediaType type, String contentType) {}
