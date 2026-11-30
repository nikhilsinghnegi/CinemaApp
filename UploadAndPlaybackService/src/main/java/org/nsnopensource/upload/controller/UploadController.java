package org.nsnopensource.upload.controller;

import lombok.RequiredArgsConstructor;
import org.nsnopensource.upload.dtos.request.UploadRequest;
import org.nsnopensource.upload.dtos.response.UploadResponse;
import org.nsnopensource.upload.service.MediaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/media/uploads")
public class UploadController {

    private final MediaService mediaService;

    @PostMapping
    public UploadResponse createUpload(@RequestBody UploadRequest request) {
        return mediaService.initializeUpload(request);
    }
}
