package com.magaza.magaza.controller;

import com.magaza.magaza.model.Review;
import com.magaza.magaza.model.Toy;
import com.magaza.magaza.service.ReviewService;
import com.magaza.magaza.service.ToyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/toys")
public class ToyController {
    private final ToyService toyService;
    private final ReviewService reviewService;

    public ToyController(ToyService toyService, ReviewService reviewService) {
        this.toyService = toyService;
        this.reviewService = reviewService;
    }

    @GetMapping("/{id}")
    public String viewToy(@PathVariable Long id, Model model) {
        Optional<Toy> toyOpt = toyService.getToyById(id);
        if (toyOpt.isPresent()) {
            Toy toy = toyOpt.get();
            model.addAttribute("toy", toy);
            model.addAttribute("category", toyService.getCategoryById(toy.getCategoryId()).orElse(null));
            model.addAttribute("manufacturer", toyService.getManufacturerById(toy.getManufacturerId()).orElse(null));
            model.addAttribute("reviews", reviewService.getReviewsForToy(id));
            model.addAttribute("avgRating", reviewService.getAverageRatingForToy(id));
            
            Review newReview = new Review();
            newReview.setToyId(id);
            model.addAttribute("newReview", newReview);
            return "toy-detail";
        }
        return "redirect:/";
    }

    @GetMapping("/new")
    public String newToyForm(Model model) {
        model.addAttribute("toy", new Toy());
        model.addAttribute("categories", toyService.getAllCategories());
        model.addAttribute("manufacturers", toyService.getAllManufacturers());
        model.addAttribute("formTitle", "Dodaj novu igračku");
        return "toy-form";
    }

    @PostMapping("/new")
    public String saveToy(@ModelAttribute Toy toy, Model model) {
        if (toy.getName() == null || toy.getName().trim().isEmpty() ||
            toy.getPrice() == null || toy.getPrice() <= 0 ||
            toy.getStockQuantity() == null || toy.getStockQuantity() < 0) {
            
            model.addAttribute("error", "Sva obavezna polja moraju biti ispravno popunjena! Cena mora biti veća od 0, a količina ne sme biti negativna.");
            model.addAttribute("toy", toy);
            model.addAttribute("categories", toyService.getAllCategories());
            model.addAttribute("manufacturers", toyService.getAllManufacturers());
            model.addAttribute("formTitle", "Dodaj novu igračku");
            return "toy-form";
        }
        
        toyService.saveToy(toy);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editToyForm(@PathVariable Long id, Model model) {
        Optional<Toy> toyOpt = toyService.getToyById(id);
        if (toyOpt.isPresent()) {
            model.addAttribute("toy", toyOpt.get());
            model.addAttribute("categories", toyService.getAllCategories());
            model.addAttribute("manufacturers", toyService.getAllManufacturers());
            model.addAttribute("formTitle", "Uredi igračku");
            return "toy-form";
        }
        return "redirect:/";
    }

    @PostMapping("/edit/{id}")
    public String updateToy(@PathVariable Long id, @ModelAttribute Toy toy, Model model) {
        if (toy.getName() == null || toy.getName().trim().isEmpty() ||
            toy.getPrice() == null || toy.getPrice() <= 0 ||
            toy.getStockQuantity() == null || toy.getStockQuantity() < 0) {
            
            model.addAttribute("error", "Sva obavezna polja moraju biti ispravno popunjena! Cena mora biti veća od 0, a količina ne sme biti negativna.");
            toy.setId(id);
            model.addAttribute("toy", toy);
            model.addAttribute("categories", toyService.getAllCategories());
            model.addAttribute("manufacturers", toyService.getAllManufacturers());
            model.addAttribute("formTitle", "Uredi igračku");
            return "toy-form";
        }
        
        toy.setId(id);
        toyService.saveToy(toy);
        return "redirect:/toys/" + id;
    }

    @PostMapping("/delete/{id}")
    public String deleteToy(@PathVariable Long id) {
        toyService.deleteToy(id);
        return "redirect:/";
    }
}
