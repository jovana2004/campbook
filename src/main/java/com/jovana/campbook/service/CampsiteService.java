package com.jovana.campbook.service;

import com.jovana.campbook.entity.Campsite;
import com.jovana.campbook.exception.DuplicateResourceException;
import com.jovana.campbook.exception.ResourceNotFoundException;
import com.jovana.campbook.repository.CampsiteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampsiteService {
    private final CampsiteRepository campsiteRepository;

    public CampsiteService(CampsiteRepository campsiteRepository) {
        this.campsiteRepository = campsiteRepository;
    }

    public List<Campsite> findAll() {
        return campsiteRepository.findAll();
    }

    public Campsite findById(Long id) {
        return campsiteRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("Campsite with id " + id + " not found"));

    }

    public Campsite create(Campsite campsite) {
        if (campsiteRepository.existsByName(campsite.getName())) {
            throw new DuplicateResourceException("Campsite with name " + campsite.getName() + " already exists");
        }
        return campsiteRepository.save(campsite);
    }

    public Campsite update(Long id, Campsite updated) {
        Campsite existing = findById(id);
        boolean nameChanged = !existing.getName().equals(updated.getName());
        if (nameChanged && campsiteRepository.existsByName(updated.getName())) {
            throw new DuplicateResourceException("Campsite with name " + updated.getName() + " already exists");
        }
        existing.setName(updated.getName());
        existing.setType(updated.getType());
        existing.setPricePerNight(updated.getPricePerNight());
        existing.setCapacity(updated.getCapacity());
        return campsiteRepository.save(existing);
    }

    public void deactivate(Long id) {
        Campsite existing = findById(id);
        existing.setActive(false);
        campsiteRepository.save(existing);
    }

}
