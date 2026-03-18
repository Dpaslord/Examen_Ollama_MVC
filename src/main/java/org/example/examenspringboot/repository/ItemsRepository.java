package org.example.examenspringboot.repository;

import org.example.examenspringboot.model.Item;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing {@link Item} documents in the MongoDB database.
 * This extends {@link MongoRepository} which provides standard CRUD operations.
 */
public interface ItemsRepository extends MongoRepository<Item, String> {

    /**
     * Finds an item by its business logic ID.
     *
     * @param id The business logic ID to search for.
     * @return An Optional containing the item if found, otherwise empty.
     */
    public Optional<Item> findById(Integer id);

    /**
     * Saves an item to the database. If it exists, it gets updated; otherwise, it is created.
     *
     * @param item The item to save.
     * @return The saved item.
     */
    public Item save(Item item);

    /**
     * Finds items that match the specified category.
     *
     * @param category The category to search for.
     * @return A list of items matching the given category.
     */
    public List<Item> findByCategory(String category);

    /**
     * Removes an item by its business logic ID.
     *
     * @param id The business logic ID of the item to remove.
     */
    public void removeById(Integer id);

    /**
     * Finds an item by its EAN (European Article Number).
     *
     * @param ean The EAN to search for.
     * @return An Optional containing the item if found, otherwise empty.
     */
    public Optional<Item> findByEAN(String ean);

    /**
     * Deletes an item by its business logic ID.
     *
     * @param id The business logic ID of the item to delete.
     */
    public void deleteById(Integer id);

    /**
     * Retrieves all items from the database.
     *
     * @return A list containing all the items.
     */
    public List<Item> findAll();
}
