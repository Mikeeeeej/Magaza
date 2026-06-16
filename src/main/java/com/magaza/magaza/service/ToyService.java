package com.magaza.magaza.service;

import com.magaza.magaza.model.Category;
import com.magaza.magaza.model.Manufacturer;
import com.magaza.magaza.model.Toy;
import com.magaza.magaza.repository.InMemoryDataStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ToyService {
    private final InMemoryDataStore dataStore;

    public ToyService(InMemoryDataStore dataStore) {
        this.dataStore = dataStore;
    }

    public List<Toy> getAllToys() {
        return dataStore.getToys();
    }

    public Optional<Toy> getToyById(Long id) {
        return dataStore.getToys().stream().filter(t -> t.getId().equals(id)).findFirst();
    }

    public List<Toy> searchToys(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllToys();
        }
        String lowerQuery = query.toLowerCase();
        return dataStore.getToys().stream()
                .filter(t -> t.getName().toLowerCase().contains(lowerQuery) || t.getDescription().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    public List<Toy> getToysByCategory(Long categoryId) {
        return dataStore.getToys().stream()
                .filter(t -> t.getCategoryId().equals(categoryId))
                .collect(Collectors.toList());
    }

    public List<Toy> getToysByManufacturer(Long manufacturerId) {
        return dataStore.getToys().stream()
                .filter(t -> t.getManufacturerId().equals(manufacturerId))
                .collect(Collectors.toList());
    }

    public void saveToy(Toy toy) {
        if (toy.getId() == null) {
            toy.setId(dataStore.nextToyId());
            dataStore.getToys().add(toy);
        } else {
            getToyById(toy.getId()).ifPresent(existing -> {
                existing.setName(toy.getName());
                existing.setDescription(toy.getDescription());
                existing.setCategoryId(toy.getCategoryId());
                existing.setManufacturerId(toy.getManufacturerId());
                existing.setPrice(toy.getPrice());
                existing.setStockQuantity(toy.getStockQuantity());
                existing.setAgeRange(toy.getAgeRange());
                existing.setImageUrl(toy.getImageUrl());
            });
        }
    }

    public void deleteToy(Long id) {
        dataStore.getToys().removeIf(t -> t.getId().equals(id));
    }

    public List<Category> getAllCategories() {
        return dataStore.getCategories();
    }

    public Optional<Category> getCategoryById(Long id) {
        return dataStore.getCategories().stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    public List<Manufacturer> getAllManufacturers() {
        return dataStore.getManufacturers();
    }

    public Optional<Manufacturer> getManufacturerById(Long id) {
        return dataStore.getManufacturers().stream().filter(m -> m.getId().equals(id)).findFirst();
    }
}
