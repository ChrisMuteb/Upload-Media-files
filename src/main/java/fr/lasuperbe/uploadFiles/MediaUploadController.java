package fr.lasuperbe.uploadFiles;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/photos")
public class MediaUploadController {
    private final MediaUploadService mediaUploadService;

    public MediaUploadController(MediaUploadService mediaUploadService) {
        this.mediaUploadService = mediaUploadService;
    }

    @PostMapping("/upload")
    public ResponseEntity<MediaFile> uploadToDB(@RequestParam("uploadingFilesDB") MultipartFile file){
        try{
            MediaFile mediaFile = mediaUploadService.save(file.getOriginalFilename(), file.getName(), file.getSize(), LocalDateTime.now());

            return ResponseEntity.ok(mediaFile);
        }catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.status(500).body(new MediaFile());
        }
    }

    @PostMapping(consumes = {MediaType.MULTIPART_FORM_DATA_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<String> upload(@RequestParam("uploadingFiles") MultipartFile file) {
        try {
            //String fileUrl = s3Service.uploadFile(file);
            // Optional: Save fileUrl to a Database here
            System.out.println(file.getSize());
            return ResponseEntity.ok("Worked");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Upload failed");
        }
    }
}
