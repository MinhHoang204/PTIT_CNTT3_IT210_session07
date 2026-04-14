package data_binding.formdata_binding_product.bai3;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/food")
public class FoodController {
    private static List<Food> foodList = new ArrayList<>();

    @PostMapping("/add")
    public String addFood(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("price") double price,
            @RequestParam("image") MultipartFile file,
            Model model
    ) {
        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn ảnh!");
            return "food/add";
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null ||
                !(fileName.endsWith(".jpg") ||
                        fileName.endsWith(".png") ||
                        fileName.endsWith(".jpeg"))) {

            model.addAttribute("error", "Chỉ chấp nhận file ảnh (.jpg, .png, .jpeg)");
            return "food/add";
        }

        if (price < 0) {
            model.addAttribute("error", "Giá phải >= 0");
            return "food/add";
        }

        try {
            File dir = new File("C:/RikkeiFood_Temp/");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String filePath = "C:/RikkeiFood_Temp/" + fileName;
            file.transferTo(new File(filePath));
            Food food = new Food(name, category, price, filePath);
            foodList.add(food);

            System.out.println("=== THÊM MÓN THÀNH CÔNG ===");
            System.out.println("Tên: " + name);
            System.out.println("Danh mục: " + category);
            System.out.println("Giá: " + price);
            System.out.println("Ảnh: " + filePath);
            System.out.println("Tổng số món: " + foodList.size());

        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Lỗi upload file!");
            return "food/add";
        }

        return "redirect:/food/add";
    }
}