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

@Controller
@RequestMapping("/items")
public class ItemController {

    private final ItemService itemService;
    private final LLMService llmService;

    public ItemController(ItemService itemService, LLMService llmService) {
        this.itemService = itemService;
        this.llmService = llmService;
    }

    @GetMapping
    public String getAllItems(Model model) {
        model.addAttribute("items", itemService.findAll());
        return "items";
    }

    @GetMapping("/{id}")
    public String getItemById(@PathVariable Integer id, Model model) {
        itemService.findById(id).ifPresent(item -> model.addAttribute("item", item));
        return "item-details";
    }

    @GetMapping("/ean/{EAN}")
    public String getItemByEAN(@PathVariable String EAN, Model model) {
        itemService.findByEAN(EAN).ifPresent(item -> model.addAttribute("item", item));
        return "item-details";
    }

    @GetMapping("/{id}/edit")
    public String showUpdateForm(@PathVariable Integer id, Model model) {
        itemService.findById(id).ifPresent(item -> model.addAttribute("item", item));
        return "item-edit";
    }

    @PostMapping("/{id}/edit")
    public String updateItem(@PathVariable Integer id, Item item) {
        itemService.findById(id).ifPresent(existingItem -> item.set_id(existingItem.get_id()));
        item.setId(id);
        itemService.save(item);
        return "redirect:/items";
    }

    @GetMapping("/statistics")
    public String getStatistics(Model model) {
        model.addAttribute("statistics", itemService.estadisticas());
        return "statistics";
    }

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
