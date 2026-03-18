package org.example.examenspringboot.repository;

import org.example.examenspringboot.model.Item;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface ItemsRepository extends MongoRepository<Item, String> {
    public Optional<Item> findById(Integer id);
    public Item save(Item item);
    public List<Item> findByCategory(String category);
    public void removeById(Integer id);
    public Optional<Item> findByEAN(String ean);
    public void deleteById(Integer id);
    public List<Item> findAll();
}
