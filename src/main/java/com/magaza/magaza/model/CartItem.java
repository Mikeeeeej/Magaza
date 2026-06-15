package com.magaza.magaza.model;

public class CartItem {
    private Long id;
    private Toy toy;
    private Integer quantity;

    public CartItem() {}

    public CartItem(Long id, Toy toy, Integer quantity) {
        this.id = id;
        this.toy = toy;
        this.quantity = quantity;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Toy getToy() { return toy; }
    public void setToy(Toy toy) { this.toy = toy; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getTotalPrice() { return toy.getPrice() * quantity; }
}
