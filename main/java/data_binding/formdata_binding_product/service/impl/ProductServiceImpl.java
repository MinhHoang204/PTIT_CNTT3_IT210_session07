package data_binding.formdata_binding_product.service.impl;

import com.cloudinary.utils.ObjectUtils;
import data_binding.formdata_binding_product.config.CloudConfig;
import data_binding.formdata_binding_product.service.ProductService;
import jakarta.servlet.ServletContext;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Map;

@Service
public class ProductServiceImpl implements ProductService {
    private ServletContext servletContext;
    private CloudConfig cloudConfig;
    public ProductServiceImpl(ServletContext servletContext, CloudConfig cloudConfig) {
        this.servletContext = servletContext;
        this.cloudConfig = cloudConfig;
    }

    private String destination_path = "";

    @Override
    public String uploadToLocal(MultipartFile file) {
        if(file!=null && !file.isEmpty()){
            String realPath = servletContext.getRealPath("/resources/images/");
            File f = new File(realPath);

            if(!f.exists()){
                f.mkdirs(); //Tạo thư mục nếu nó chưa tồn tại
            }

            destination_path = f.getAbsolutePath()+"/"+file.getOriginalFilename();
            try {
                file.transferTo(new File(destination_path));
                return file.getOriginalFilename();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return "";
    }

    @Override
    public String uploadToCloud(MultipartFile file) {
        if(file!=null && !file.isEmpty()){
            try {
                Map upload = cloudConfig.cloudinary().uploader().upload(destination_path, ObjectUtils.emptyMap());
                return upload.get("secure_url").toString();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return "";
    }
}
