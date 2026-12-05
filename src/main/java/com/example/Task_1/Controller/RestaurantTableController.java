package com.example.Task_1.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Task_1.Model.RestaurantTable;
import com.example.Task_1.Service.RestaurantTableServices;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/tables")
public class RestaurantTableController {
    public final RestaurantTableServices services;

    RestaurantTableController(RestaurantTableServices services) {
        this.services = services;
    }

    @PostMapping
    public RestaurantTable addTable(@RequestBody RestaurantTable table) {
        return services.saveTab(table);
    }

    @GetMapping
    public List<RestaurantTable> getALL() {
        return services.getAllTab();
    }

    @GetMapping("/{id}")
    public RestaurantTable getTabById(@PathVariable("id") Long id) {
        return services.getTabById(id);
    }

    @PutMapping("/{id}")
    public RestaurantTable updateTab(@PathVariable("id") Long id, @RequestBody RestaurantTable table) {
        return services.updateTabl(id, table);
    }

    @DeleteMapping("/{id}")
    public void delTabById(@PathVariable("id") Long id) {
        services.deleteTabById(id);
    }
}