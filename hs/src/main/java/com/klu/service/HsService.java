package com.klu.service;

import com.klu.model.ServiceItem;
import com.klu.repository.HsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HsService {

	
    @Autowired
    private HsRepository serviceItemRepository;

    // Fetch all services
    public List<ServiceItem> getAllServices() {
        return serviceItemRepository.findAll();
    }

    // Fetch services by category
    public List<ServiceItem> getServicesByCategory(String category) {
        return serviceItemRepository.findByCategory(category);
    }

    // Add a new service item
    public ServiceItem addServiceItem(ServiceItem serviceItem) {
        return serviceItemRepository.save(serviceItem);
    }

    // Update an existing service item
    public ServiceItem updateServiceItem(Long id, ServiceItem serviceItem) {
        if(serviceItemRepository.existsById(id)) {
            serviceItem.setId(id);
            return serviceItemRepository.save(serviceItem);
        }
        return null;
    }

    // Delete a service item
    public void deleteServiceItem(Long id) {
        serviceItemRepository.deleteById(id);
    }
}
