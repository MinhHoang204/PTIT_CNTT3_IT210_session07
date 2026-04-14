package data_binding.formdata_binding_product.bai2;

import jdk.jfr.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/dish")
public class DishController {
    @Autowired
    private CategoryService categoryService;

    @ModelAttribute("categories")
    public List<Category> loadCategories() {
        return categoryService.findAll();
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish/add";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("dish", dishService.findById(id));
        return "dish/edit";
    }

    @GetMapping("/search")
    public String showSearchForm() {
        return "dish/search";
    }
}