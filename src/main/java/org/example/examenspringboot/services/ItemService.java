package org.example.examenspringboot.services;

import org.example.examenspringboot.exception.ItemAlreadyExistsException;
import org.example.examenspringboot.model.Estadistic;
import org.example.examenspringboot.model.Item;
import org.example.examenspringboot.repository.ItemsRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service class for managing items.
 * Handles the business logic related to items, including CRUD operations and statistics generation.
 */
@Service
public class ItemService {
    public final ItemsRepository itemsRepository;
    private final LLMService lLMService;

    /**
     * Constructor for ItemService.
     *
     * @param itemsRepository The repository for item data access.
     * @param lLMService      The service for generating language model recommendations.
     */
    public ItemService(ItemsRepository itemsRepository, LLMService lLMService) {
        this.itemsRepository = itemsRepository;
        this.lLMService = lLMService;
    }

    /**
     * Retrieves an item by its ID.
     *
     * @param id The ID of the item.
     * @return An Optional containing the item if found, otherwise empty.
     */
    public Optional<Item> findById(Integer id) {
        return itemsRepository.findById(id);
    }

    /**
     * Saves an item.
     * Throws an {@link ItemAlreadyExistsException} if trying to create an item that already exists.
     * Updates an item if it already exists with the same ID.
     *
     * @param item The item to save.
     * @return The saved item.
     * @throws ItemAlreadyExistsException if an item with the same ID already exists during creation.
     */
    public Item save(Item item) {
        // Para actualizaciones, el _id ya vendrá populado desde el formulario HTML.
        // Si no tiene _id pero ya existe un elemento con el mismo "id", lanzamos la excepción,
        // esto evita lanzar la excepción cuando es una actualización (que ya tiene _id).
        if (item.get_id() == null && item.getId() != null && itemsRepository.findById(item.getId()).isPresent()) {
            throw new ItemAlreadyExistsException("Este item con id " + item.getId() + " ya existe.");
        }
        return itemsRepository.save(item);
    }

    /**
     * Deletes an item by its ID.
     *
     * @param id The ID of the item to delete.
     */
    public void deleteById(Integer id) {
        itemsRepository.deleteById(id);
    }

    /**
     * Retrieves all items.
     *
     * @return A list of all items.
     */
    public List<Item> findAll() {
        return itemsRepository.findAll();
    }

    /**
     * Generates statistics about the items.
     * It counts total items, finds items with low stock (count < 100),
     * and compiles a list of manufacturers.
     * It also requests a recommendation based on the generated statistics.
     *
     * @return An {@link Estadistic} object containing the statistics.
     */
    public Estadistic estadisticas() {
        var estadisticas = new Estadistic();
        List<Item> allItems = itemsRepository.findAll();
        estadisticas.setCount(allItems.size());
        List<Item> menos100 = new ArrayList<>();
        for (Item item : allItems) {
            if (item.getCount() < 100) {
                menos100.add(item);
            }
        }
        estadisticas.setItems(menos100);
        
        List<String> manufacturers = new ArrayList<>();
        for (Item item : allItems) {
            if (item.getManufacturer() != null) {
                manufacturers.add(item.getManufacturer());
            }
        }
        estadisticas.setManufacturer(manufacturers);
        generateRecomendacionEstadisticas(estadisticas);

        return estadisticas;
    }

    /**
     * Generates AI recommendations based on statistics.
     *
     * @param estadistic The statistics used to generate recommendations.
     * @return A string with the generated recommendations, or a default message if statistics are not provided.
     */
    public String generateRecomendacionEstadisticas(Estadistic estadistic){

        if(estadistic != null){
            return lLMService.generateRecomendacionEstadisticas(estadistic.toString());
        } else{
            return "No se han encontrado estadisticas";
        }
    }

    /**
     * Finds items by category.
     *
     * @param category The category to search for.
     * @return A list of items that belong to the category.
     */
    public List<Item> findByCategory(String category) {
        return itemsRepository.findByCategory(category);
    }

    /**
     * Updates the category for all items in a specified category to a new category.
     *
     * @param category    The original category.
     * @param newCategory The new category.
     * @return A list of items with the updated category.
     */
    public List<Item> updateCategory(String category, String newCategory) {
        List<Item> items = itemsRepository.findByCategory(category);
        List<Item> updatedItems = new ArrayList<>();
        for (Item item : items) {
            item.setCategory(newCategory);
            updatedItems.add(itemsRepository.save(item));
        }
        return updatedItems;
    }

    /**
     * Retrieves an item by its EAN.
     *
     * @param ean The EAN of the item.
     * @return An Optional containing the item if found, otherwise empty.
     */
    public Optional<Item> findByEAN(String ean) {
        return itemsRepository.findByEAN(ean);
    }

}
