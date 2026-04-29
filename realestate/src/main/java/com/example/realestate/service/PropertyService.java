package com.example.realestate.service;

import com.example.realestate.entity.Property;
import com.example.realestate.repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {

    @Autowired
    private PropertyRepository repository;

    public List<Property> getAllProperties() {
        return repository.findAll();
    }

    public Property getPropertyById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Property saveProperty(Property property) {
        return repository.save(property);
    }

    public Property updateProperty(Long id, Property updatedProperty) {
        Property property = repository.findById(id).orElse(null);

        if (property != null) {
            property.setTitle(updatedProperty.getTitle());
            property.setLocation(updatedProperty.getLocation());
            property.setBhk(updatedProperty.getBhk());
            property.setPrice(updatedProperty.getPrice());
            property.setDescription(updatedProperty.getDescription());

            return repository.save(property);
        }

        return null;
    }

    public void deleteProperty(Long id) {
        repository.deleteById(id);
    }
}