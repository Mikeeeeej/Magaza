package com.magaza.magaza.controller;

import com.magaza.magaza.model.CartItem;
import com.magaza.magaza.service.CartService;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {
    private final CartService cartService;

    public GlobalControllerAdvice(CartService cartService) {
        this.cartService = cartService;
    }

    @ModelAttribute("cartCount")
    public int getCartCount() {
        return cartService.getCartItems().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}
