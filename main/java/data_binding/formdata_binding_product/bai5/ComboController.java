package data_binding.formdata_binding_product.bai5;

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
import java.util.UUID;

@Controller
@RequestMapping("/combo")
public class ComboController {
    private static List<Combo> comboList = new ArrayList<>();

    @PostMapping("/add")
    public String addCombo(
            @RequestParam("name") String name,
            @RequestParam(value = "itemList", required = false) List<String> itemList,
            @RequestParam("banner") MultipartFile file,
            Model model
    ) {

        if (itemList == null || itemList.size() < 2) {
            model.addAttribute("error", "Combo phải có ít nhất 2 món!");
            return "combo/add";
        }

        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng chọn banner!");
            return "combo/add";
        }

        try {
            File dir = new File("C:/RikkeiFood_Temp/");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String originalName = file.getOriginalFilename();
            String uniqueName = UUID.randomUUID() + "_" + originalName;

            String filePath = "C:/RikkeiFood_Temp/" + uniqueName;
            file.transferTo(new File(filePath));
            Combo combo = new Combo(name, itemList, filePath);
            comboList.add(combo);
            String json = "{ \"name\": \"" + name + "\", \"items\": " + itemList + ", \"banner\": \"" + filePath + "\" }";

            System.out.println("=== COMBO CREATED ===");
            System.out.println(json);
            System.out.println("Tổng combo: " + comboList.size());

        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Lỗi upload file!");
            return "combo/add";
        }

        return "redirect:/combo/add";
    }
}