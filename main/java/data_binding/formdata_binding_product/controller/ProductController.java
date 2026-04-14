package data_binding.formdata_binding_product.controller;

import data_binding.formdata_binding_product.model.dto.Product;
import data_binding.formdata_binding_product.model.dto.ProductDTO;
import data_binding.formdata_binding_product.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/products")
public class ProductController {
    private ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/add")
    public String initAddProduct(Model model){
        ProductDTO productDTO = new ProductDTO();
        model.addAttribute("productDTO",productDTO);
        return "addProduct";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute("productDTO")ProductDTO productDTO, Model model){
        Product  product = new Product();
        product.setProId(productDTO.getProId());
        product.setProName(productDTO.getProName());
        product.setProducer(productDTO.getProducer());
        product.setYearMaking(productDTO.getYearMaking());
        product.setPrice(productDTO.getPrice());
        product.setExepireDate(productDTO.getExepireDate());

        //upload ảnh xong mới lấy tên ảnh lưu vào product
        product.setImageName(productService.uploadToLocal(productDTO.getProductImage()));

        //gọi upload lên cloud:
        String urlProductCloud = productService.uploadToCloud(productDTO.getProductImage());
        model.addAttribute("urlProductCloud",urlProductCloud);

        model.addAttribute("product",product);
        return "viewProduct";
    }
}
