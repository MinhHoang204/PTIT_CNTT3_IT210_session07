package data_binding.formdata_binding_product.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebInit extends AbstractAnnotationConfigDispatcherServletInitializer {
    private final String TMP_FILE = "";  //Đây là đường dẫn fix trong ổ đĩa
    private final Long MAX_FILE_SIZE = 20*1024*1024L; //Giới hạn tối đa 1 file 20MB
    private final Long MAX_REQUEST_SIZE = 50*1024*1024L; // Tối đa 1 lần upload 50MB
    private final Integer FILE_SIZE_THRE_SHOLD = 0;
    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[]{WebConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        registration.setMultipartConfig(new MultipartConfigElement(TMP_FILE, MAX_FILE_SIZE, MAX_REQUEST_SIZE, FILE_SIZE_THRE_SHOLD));
    }
}
