package data_binding.formdata_binding_product.model.dto;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

public class ProductDTO {
    private String proId;
    private String proName;
    private String producer;
    private Integer yearMaking;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date exepireDate;
    private Double price;
    private MultipartFile productImage;

    public ProductDTO() {
    }

    public ProductDTO(String proId, String proName, String producer, Integer yearMaking, Date exepireDate, Double price, MultipartFile productImage) {
        this.proId = proId;
        this.proName = proName;
        this.producer = producer;
        this.yearMaking = yearMaking;
        this.exepireDate = exepireDate;
        this.price = price;
        this.productImage = productImage;
    }

    public MultipartFile getProductImage() {
        return productImage;
    }

    public void setProductImage(MultipartFile productImage) {
        this.productImage = productImage;
    }

    public Date getExepireDate() {
        return exepireDate;
    }

    public void setExepireDate(Date exepireDate) {
        this.exepireDate = exepireDate;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getProducer() {
        return producer;
    }

    public void setProducer(String producer) {
        this.producer = producer;
    }

    public String getProId() {
        return proId;
    }

    public void setProId(String proId) {
        this.proId = proId;
    }

    public String getProName() {
        return proName;
    }

    public void setProName(String proName) {
        this.proName = proName;
    }

    public Integer getYearMaking() {
        return yearMaking;
    }

    public void setYearMaking(Integer yearMaking) {
        this.yearMaking = yearMaking;
    }
}
