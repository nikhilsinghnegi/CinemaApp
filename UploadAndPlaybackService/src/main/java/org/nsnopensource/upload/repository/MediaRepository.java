package org.nsnopensource.upload.repository;

import org.nsnopensource.upload.entity.Media;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MediaRepository extends CrudRepository<Media, UUID> {
}
