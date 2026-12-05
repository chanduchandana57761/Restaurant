package com.example.Task_1.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.Task_1.DAO.RestaurantTableDAO;
import com.example.Task_1.Model.RestaurantTable;

@Service
public class RestaurantTableServices {
    public final RestaurantTableDAO dao;

    RestaurantTableServices(RestaurantTableDAO dao) {
        this.dao = dao;
    }

    public RestaurantTable saveTab(RestaurantTable table) {
        return dao.saveTable(table);
    }

    public List<RestaurantTable> getAllTab() {
        return dao.getAllTables();
    }

    public RestaurantTable getTabById(Long id) {
        return dao.GetTableById(id);
    }

    public RestaurantTable updateTabl(Long id, RestaurantTable table) {
        return dao.updateTable(id, table);
    }

    public void deleteTabById(Long id) {
        dao.deleteTableById(id);
    }
}