package com.magaza.magaza.controller;

import com.magaza.magaza.model.Review;
import com.magaza.magaza.service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/toys")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/{id}/review")
    public String addReview(@PathVariable Long id, @ModelAttribute Review review, RedirectAttributes redirectAttributes) {
        if (review.getReviewerName() == null || review.getReviewerName().trim().isEmpty() ||
            review.getComment() == null || review.getComment().trim().isEmpty() ||
            review.getRating() == null || review.getRating() < 1 || review.getRating() > 5) {
            
            redirectAttributes.addFlashAttribute("reviewError", "Sva polja za ocenu moraju biti popunjena, a ocena mora biti između 1 i 5 zvezdica!");
            return "redirect:/toys/" + id;
        }

        review.setToyId(id);
        reviewService.addReview(review);
        redirectAttributes.addFlashAttribute("reviewSuccess", "Hvala Vam na recenziji! Vaše mišljenje nam puno znači.");
        return "redirect:/toys/" + id;
    }
}
