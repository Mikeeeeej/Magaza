package com.magaza.magaza.controller;

import com.magaza.magaza.service.CartService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public String viewCart(Model model) {
        model.addAttribute("items", cartService.getCartItems());
        model.addAttribute("total", cartService.getCartTotal());
        return "cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long toyId, @RequestParam(defaultValue = "1") Integer quantity, RedirectAttributes redirectAttributes) {
        cartService.addToCart(toyId, quantity);
        redirectAttributes.addFlashAttribute("successMessage", "Igračka je uspešno dodata u korpu!");
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String updateQuantity(@RequestParam Long itemId, @RequestParam Integer quantity, RedirectAttributes redirectAttributes) {
        cartService.updateQuantity(itemId, quantity);
        redirectAttributes.addFlashAttribute("successMessage", "Količina je uspešno ažurirana!");
        return "redirect:/cart";
    }

    @PostMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        cartService.removeFromCart(id);
        redirectAttributes.addFlashAttribute("successMessage", "Igračka je uklonjena iz korpe!");
        return "redirect:/cart";
    }

    @PostMapping("/checkout")
    public String checkout(RedirectAttributes redirectAttributes) {
        boolean success = cartService.checkout();
        if (success) {
            redirectAttributes.addFlashAttribute("successMessage", "Uspešna kupovina! Hvala Vam na poverenju. Vaša porudžbina se obrađuje.");
            return "redirect:/";
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Kupovina nije uspela. Proverite dostupne količine na zalihama.");
            return "redirect:/cart";
        }
    }
}
