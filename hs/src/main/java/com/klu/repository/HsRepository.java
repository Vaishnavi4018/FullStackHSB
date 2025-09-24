package com.klu.repository;

import com.klu.model.ServiceItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HsRepository extends JpaRepository<ServiceItem, Long> {
    List<ServiceItem> findByCategory(String category);  // Custom query to fetch by category
}
