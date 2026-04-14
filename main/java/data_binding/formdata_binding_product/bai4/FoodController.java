package data_binding.formdata_binding_product.bai4;

import data_binding.formdata_binding_product.bai3.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
            RedirectAttributes redirectAttributes,
            Model model
    ) {

        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn ảnh!");
            return "food/add";
        }

        String originalFileName = file.getOriginalFilename();
        if (originalFileName == null ||
                !(originalFileName.endsWith(".jpg")
                        || originalFileName.endsWith(".png")
                        || originalFileName.endsWith(".jpeg"))) {

            model.addAttribute("error", "Chỉ chấp nhận .jpg, .png, .jpeg");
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

            String uniqueFileName = System.currentTimeMillis() + "_" + originalFileName;
            String filePath = "C:/RikkeiFood_Temp/" + uniqueFileName;
            file.transferTo(new File(filePath));
            Food food = new Food(name, category, price, filePath);
            foodList.add(food);
            int id = foodList.size() - 1;
            redirectAttributes.addFlashAttribute("message", "Thêm món thành công!");
            return "redirect:/food/detail?id=" + id;

        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Lỗi upload file!");
            return "food/add";
        }
    }

    @GetMapping("/detail")
    public String foodDetail(@RequestParam("id") int id, Model model) {
        if (id < 0 || id >= foodList.size()) {
            model.addAttribute("error", "Không tìm thấy món ăn!");
            return "error";
        }

        Food food = foodList.get(id);
        model.addAttribute("food", food);
        return "food/detail";
    }
}