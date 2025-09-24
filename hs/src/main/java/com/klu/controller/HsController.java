package com.klu.controller;

import com.klu.model.ServiceItem;
import com.klu.service.HsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class HsController {

    @Autowired
    private HsService serviceItemService;

    // Get all services
    @GetMapping
    public List<ServiceItem> getAllServices() {
        return serviceItemService.getAllServices();
    }

    // Get services by category
    @GetMapping("/category/{category}")
    public List<ServiceItem> getServicesByCategory(@PathVariable String category) {
        return serviceItemService.getServicesByCategory(category);
    }

    // Add a new service
    @PostMapping
    public ServiceItem addService(@RequestBody ServiceItem serviceItem) {
        return serviceItemService.addServiceItem(serviceItem);
    }

    // Update an existing service
    @PutMapping("/{id}")
    public ServiceItem updateService(@PathVariable Long id, @RequestBody ServiceItem serviceItem) {
        return serviceItemService.updateServiceItem(id, serviceItem);
    }

    // Delete a service
    @DeleteMapping("/{id}")
    public void deleteService(@PathVariable Long id) {
        serviceItemService.deleteServiceItem(id);
    }
}
