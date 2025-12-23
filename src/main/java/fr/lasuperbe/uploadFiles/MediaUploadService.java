package fr.lasuperbe.uploadFiles;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MediaUploadService {

    private final MediaUploadRepository mediaUploadRepository;


    public MediaUploadService(MediaUploadRepository mediaUploadRepository) {
        this.mediaUploadRepository = mediaUploadRepository;
    }

    public MediaFile save(String name, String url, long size, LocalDateTime createdAt) {
        MediaFile media = new MediaFile();
        media.setFileName(name);
        media.setFileUrl(url);
        media.setFileSize(size);
        media.setCreatedAt(createdAt);

        return mediaUploadRepository.save(media);
    }
}
