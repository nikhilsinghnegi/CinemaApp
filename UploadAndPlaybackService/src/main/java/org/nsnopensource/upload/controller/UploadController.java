package org.nsnopensource.upload.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.nsnopensource.upload.dtos.request.UploadRequest;
import org.nsnopensource.upload.dtos.response.UploadResponse;
import org.nsnopensource.upload.service.MediaService;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/media/uploads")
@Slf4j
public class UploadController {

    private final MediaService mediaService;

    @PostMapping
    public UploadResponse createUpload(@RequestBody UploadRequest request) {
        log.info("request reached to createUpload");
        return mediaService.initializeUpload(request);
    }

    @PostMapping("/{mediaId}/complete")
    public ResponseEntity markCompleted(@PathVariable String mediaId) {
        log.info("request reached to markCompleted");
        mediaService.markUploadComplete(mediaId);
        return new ResponseEntity<>(HttpStatusCode.valueOf(200));
    }
}
