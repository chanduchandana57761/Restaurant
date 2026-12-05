package com.example.Task_1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Task_1.Model.RestaurantTable;

public interface RestaurantTableRepository extends JpaRepository<RestaurantTable, Long> {
}