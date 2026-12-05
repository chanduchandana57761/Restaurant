package com.example.Task_1.DAO;

import java.util.List;
import org.springframework.stereotype.Component;
import com.example.Task_1.Model.RestaurantTable;
import com.example.Task_1.Repository.RestaurantTableRepository;

@Component
public class RestaurantTableDAO {
    private final RestaurantTableRepository repository;

    RestaurantTableDAO(RestaurantTableRepository repository) {
        this.repository = repository;
    }

    public RestaurantTable saveTable(RestaurantTable table) {
        return repository.save(table);
    }

    public List<RestaurantTable> getAllTables() {
        return repository.findAll();
    }

    public RestaurantTable GetTableById(Long id) {
        return repository.findById(id).get();
    }

    public RestaurantTable updateTable(Long id, RestaurantTable table) {
        RestaurantTable oldData = repository.findById(id).orElseThrow();
        oldData.setTableNumber(table.getTableNumber());
        oldData.setSeatingCapacity(table.getSeatingCapacity());
        oldData.setTableType(table.getTableType());
        oldData.setFloorNumber(table.getFloorNumber());
        oldData.setAvailabilityStatus(table.getAvailabilityStatus());
        oldData.setReservationDate(table.getReservationDate());
        return repository.save(oldData);
    }

    public void deleteTableById(Long id) {
        repository.deleteById(id);
    }
}