package data_binding.formdata_binding_product.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface ProductService {
    String uploadToLocal(MultipartFile file);

    String uploadToCloud(MultipartFile file);
}
