package org.example.session8.services;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.example.session8.dto.request.ReaderCreateDTO;
import org.example.session8.entities.Reader;
import org.example.session8.repositories.ReaderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReaderService {

    private final ReaderRepository readerRepository;
    private final Cloudinary cloudinary;

    public Reader createReader(ReaderCreateDTO dto) {
        if (readerRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email đã tồn tại.");
        }

        MultipartFile file = dto.getAvatarFile();
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File tải lên phải là hình ảnh (png, jpg, jpeg)");
        }

        String originalFilename = file.getOriginalFilename();
        if (originalFilename != null) {
            String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1).toLowerCase();
            List<String> allowedExtensions = Arrays.asList("png", "jpg", "jpeg");
            if (!allowedExtensions.contains(extension)) {
                throw new IllegalArgumentException("File tải lên phải là hình ảnh (png, jpg, jpeg)");
            }
        } else {
            throw new IllegalArgumentException("File tải lên phải là hình ảnh (png, jpg, jpeg)");
        }

        try {
            Map uploadResult = cloudinary.uploader().upload(dto.getAvatarFile().getBytes(), ObjectUtils.emptyMap());
            String avatarUrl = uploadResult.get("url").toString();

            Reader reader = new Reader();
            reader.setEmail(dto.getEmail());
            reader.setFullName(dto.getFullName());
            reader.setPhoneNumber(dto.getPhoneNumber());
            reader.setAddress(dto.getAddress());
            reader.setAvatar(avatarUrl);

            return readerRepository.save(reader);
        } catch (IOException e) {
            throw new RuntimeException("Lỗi khi upload ảnh", e);
        }
    }
}
