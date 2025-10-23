package com.nobroker.nobroker.service;

import com.nobroker.nobroker.entity.Photo;
import com.nobroker.nobroker.entity.Property;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface PhotoService {
    List<Photo> uploadPhotos(List<MultipartFile> files, Property property);
}
