package com.nobroker.nobroker.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.nobroker.nobroker.entity.Photo;
import com.nobroker.nobroker.entity.Property;
import com.nobroker.nobroker.repository.PhotoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class PhotoServiceImpl implements PhotoService{
    private final PhotoRepository photoRepository;
    private final Cloudinary cloudinary;

    public PhotoServiceImpl(PhotoRepository photoRepository, Cloudinary cloudinary) {
        this.photoRepository = photoRepository;
        this.cloudinary = cloudinary;
    }

    @Override
    public List<Photo> uploadPhotos(List<MultipartFile> files, Property property){
        List<Photo> photos=new ArrayList<>();

        try{
            for (MultipartFile file : files) {
                Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
                String imageUrl = uploadResult.get("secure_url").toString();

                Photo photo = new Photo();
                photo.setProperty(property);
                photo.setImageUrl(imageUrl);

                photos.add(photoRepository.save(photo));
            }
        }
        catch (IOException e) {
            throw new RuntimeException("Error uploading photos", e);
        }

        return photos;
    }
}
