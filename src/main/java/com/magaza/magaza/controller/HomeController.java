package com.magaza.magaza.controller;

import com.magaza.magaza.model.Toy;
import com.magaza.magaza.service.ToyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {
    private final ToyService toyService;

    public HomeController(ToyService toyService) {
        this.toyService = toyService;
    }

    @GetMapping("/")
    public String index(
            @RequestParam(value = "cat", required = false) Long categoryId,
            @RequestParam(value = "brand", required = false) Long manufacturerId,
            @RequestParam(value = "q", required = false) String searchQ,
            Model model
    ) {
        List<Toy> toys;
        String filterTitle = "Sve Igračke";

        if (categoryId != null) {
            toys = toyService.getToysByCategory(categoryId);
            toyService.getCategoryById(categoryId).ifPresent(c -> model.addAttribute("selectedCategory", c));
            filterTitle = toyService.getCategoryById(categoryId).map(c -> "Kategorija: " + c.getName()).orElse("Sve Igračke");
        } else if (manufacturerId != null) {
            toys = toyService.getToysByManufacturer(manufacturerId);
            toyService.getManufacturerById(manufacturerId).ifPresent(m -> model.addAttribute("selectedBrand", m));
            filterTitle = toyService.getManufacturerById(manufacturerId).map(m -> "Brend: " + m.getName()).orElse("Sve Igračke");
        } else if (searchQ != null && !searchQ.trim().isEmpty()) {
            toys = toyService.searchToys(searchQ);
            model.addAttribute("searchQuery", searchQ);
            filterTitle = "Rezultati pretrage za: \"" + searchQ + "\"";
        } else {
            toys = toyService.getAllToys();
        }

        model.addAttribute("toys", toys);
        model.addAttribute("categories", toyService.getAllCategories());
        model.addAttribute("manufacturers", toyService.getAllManufacturers());
        model.addAttribute("filterTitle", filterTitle);
        return "index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("categories", toyService.getAllCategories());
        model.addAttribute("manufacturers", toyService.getAllManufacturers());
        return "about";
    }
}
