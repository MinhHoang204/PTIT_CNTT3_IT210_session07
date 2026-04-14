package data_binding.formdata_binding_product.model.dto;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class Product {
    private String proId;
    private String proName;
    private String producer;
    private Integer yearMaking;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date exepireDate;
    private Double price;
    private String imageName;

    public Product() {
    }

    public Product(String proId, String proName, String producer, Integer yearMaking, Date exepireDate, Double price, String imageName) {
        this.proId = proId;
        this.proName = proName;
        this.producer = producer;
        this.yearMaking = yearMaking;
        this.exepireDate = exepireDate;
        this.price = price;
        this.imageName = imageName;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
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
