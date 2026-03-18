package org.example.examenspringboot.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

/**
 * Model class representing an Item.
 * This class maps to a document in the "Items" collection within the database.
 */
@Data
@Document(collection = "Items")
public class Item {

    /**
     * The unique identifier assigned by the database (MongoDB).
     */
    @Id
    private String _id;

    /**
     * The business logic identifier for the item.
     */
    private Integer id;

    /**
     * The title or name of the item.
     */
    private String title;

    /**
     * The price of the item.
     */
    private double price;

    /**
     * A description of the item.
     */
    private String description;

    /**
     * The category the item belongs to.
     */
    private String category;

    /**
     * An image URL or path for the item.
     */
    private String image;

    /**
     * The user rating of the item.
     */
    private double rate;

    /**
     * The stock count for the item.
     */
    private int count;

    /**
     * The color of the item.
     */
    private String color;

    /**
     * The European Article Number (EAN) for the item.
     */
    private String EAN;

    /**
     * The manufacturer of the item.
     */
    private String manufacturer;

}
