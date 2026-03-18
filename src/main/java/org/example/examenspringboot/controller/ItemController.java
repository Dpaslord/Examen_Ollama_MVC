package org.example.examenspringboot.controller;

import org.example.examenspringboot.model.Estadistic;
import org.example.examenspringboot.model.Item;
import org.example.examenspringboot.services.ItemService;
import org.example.examenspringboot.services.LLMService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controller for managing items.
 * Handles web requests related to items, such as displaying, editing, and viewing statistics.
 */
@Controller
@RequestMapping("/items")
public class ItemController {

    private final ItemService itemService;
    private final LLMService llmService;

    /**
     * Constructor for ItemController.
     *
     * @param itemService The service for item operations.
     * @param llmService  The service for large language model operations.
     */
    public ItemController(ItemService itemService, LLMService llmService) {
        this.itemService = itemService;
        this.llmService = llmService;
    }

    /**
     * Handles the request to retrieve all items.
     *
     * @param model The model to which the items will be added.
     * @return The view name for displaying the items.
     */
    @GetMapping
    public String getAllItems(Model model) {
        model.addAttribute("items", itemService.findAll());
        return "items";
    }

    /**
     * Handles the request to retrieve an item by its ID.
     *
     * @param id    The ID of the item.
     * @param model The model to which the item will be added.
     * @return The view name for displaying the item details.
     */
    @GetMapping("/{id}")
    public String getItemById(@PathVariable Integer id, Model model) {
        itemService.findById(id).ifPresent(item -> model.addAttribute("item", item));
        return "item-details";
    }

    /**
     * Handles the request to retrieve an item by its EAN.
     *
     * @param EAN   The EAN of the item.
     * @param model The model to which the item will be added.
     * @return The view name for displaying the item details.
     */
    @GetMapping("/ean/{EAN}")
    public String getItemByEAN(@PathVariable String EAN, Model model) {
        itemService.findByEAN(EAN).ifPresent(item -> model.addAttribute("item", item));
        return "item-details";
    }

    /**
     * Handles the request to show the update form for an item.
     *
     * @param id    The ID of the item to update.
     * @param model The model to which the item will be added.
     * @return The view name for the item edit form.
     */
    @GetMapping("/{id}/edit")
    public String showUpdateForm(@PathVariable Integer id, Model model) {
        itemService.findById(id).ifPresent(item -> model.addAttribute("item", item));
        return "item-edit";
    }

    /**
     * Handles the request to update an item.
     *
     * @param id   The ID of the item to update.
     * @param item The updated item data.
     * @return A redirect to the items list view.
     */
    @PostMapping("/{id}/edit")
    public String updateItem(@PathVariable Integer id, Item item) {
        itemService.findById(id).ifPresent(existingItem -> item.set_id(existingItem.get_id()));
        item.setId(id);
        itemService.save(item);
        return "redirect:/items";
    }

    /**
     * Handles the request to view item statistics.
     *
     * @param model The model to which the statistics will be added.
     * @return The view name for displaying the statistics.
     */
    @GetMapping("/statistics")
    public String getStatistics(Model model) {
        model.addAttribute("statistics", itemService.estadisticas());
        return "statistics";
    }

    /**
     * Handles the request to view AI-generated recommendations based on statistics.
     *
     * @param model The model to which the recommendation will be added.
     * @return The view name for displaying the recommendations.
     */
    @GetMapping("/recommendations")
    public String getRecommendations(Model model) {
        Estadistic stats = itemService.estadisticas();
        String seed = "Total de items: " + stats.getCount() +
                      ", Items con bajo stock: " + stats.getItems().size() +
                      ", Fabricantes: " + stats.getManufacturer().size();
        String recommendation = llmService.generateRecomendacionEstadisticas(seed);
        model.addAttribute("recommendation", recommendation);
        return "recommendations";
    }
}
