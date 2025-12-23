package fr.lasuperbe.uploadFiles;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MediaUploadRepository extends JpaRepository<MediaFile, Long> {
}
