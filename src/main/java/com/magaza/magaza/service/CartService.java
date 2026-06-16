package com.magaza.magaza.service;

import com.magaza.magaza.model.CartItem;
import com.magaza.magaza.model.Toy;
import com.magaza.magaza.repository.InMemoryDataStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {
    private final InMemoryDataStore dataStore;
    private final ToyService toyService;

    public CartService(InMemoryDataStore dataStore, ToyService toyService) {
        this.dataStore = dataStore;
        this.toyService = toyService;
    }

    public List<CartItem> getCartItems() {
        return dataStore.getCartItems();
    }

    public void addToCart(Long toyId, int quantity) {
        Optional<Toy> toyOpt = toyService.getToyById(toyId);
        if (toyOpt.isPresent()) {
            Toy toy = toyOpt.get();
            Optional<CartItem> existing = dataStore.getCartItems().stream()
                    .filter(item -> item.getToy().getId().equals(toyId))
                    .findFirst();

            if (existing.isPresent()) {
                CartItem item = existing.get();
                int newQty = item.getQuantity() + quantity;
                if (newQty <= toy.getStockQuantity()) {
                    item.setQuantity(newQty);
                } else {
                    item.setQuantity(toy.getStockQuantity());
                }
            } else {
                if (quantity <= toy.getStockQuantity()) {
                    CartItem newItem = new CartItem(dataStore.nextCartItemId(), toy, quantity);
                    dataStore.getCartItems().add(newItem);
                }
            }
        }
    }

    public void updateQuantity(Long itemId, int quantity) {
        dataStore.getCartItems().stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst()
                .ifPresent(item -> {
                    Toy toy = item.getToy();
                    if (quantity <= 0) {
                        removeFromCart(itemId);
                    } else if (quantity <= toy.getStockQuantity()) {
                        item.setQuantity(quantity);
                    } else {
                        item.setQuantity(toy.getStockQuantity());
                    }
                });
    }

    public void removeFromCart(Long itemId) {
        dataStore.getCartItems().removeIf(item -> item.getId().equals(itemId));
    }

    public void clearCart() {
        dataStore.getCartItems().clear();
    }

    public double getCartTotal() {
        return dataStore.getCartItems().stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    public boolean checkout() {
        List<CartItem> items = getCartItems();
        if (items.isEmpty()) {
            return false;
        }

        for (CartItem item : items) {
            if (item.getQuantity() > item.getToy().getStockQuantity()) {
                return false;
            }
        }

        for (CartItem item : items) {
            Toy toy = item.getToy();
            toy.setStockQuantity(toy.getStockQuantity() - item.getQuantity());
        }

        clearCart();
        return true;
    }
}
