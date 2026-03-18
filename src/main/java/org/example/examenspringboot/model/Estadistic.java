package org.example.examenspringboot.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Transient;

import java.util.List;

/**
 * Model class representing store statistics.
 * It contains aggregated data such as total item count, items with low stock, and a list of manufacturers.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Estadistic {

    /**
     * The total count of items.
     */
    private int count;

    /**
     * A list of items that have low stock.
     */
    private List<Item> items;

    /**
     * A list of manufacturers available.
     */
    private List<String> manufacturer;

    /**
     * An AI-generated recommendation based on the statistics.
     * This field is transient and not persisted in a database.
     */
    @Transient
    private String recomendacion;
}
