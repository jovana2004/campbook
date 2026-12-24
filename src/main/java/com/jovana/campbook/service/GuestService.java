package com.jovana.campbook.service;

import com.jovana.campbook.entity.Guest;
import com.jovana.campbook.exception.DuplicateResourceException;
import com.jovana.campbook.exception.ResourceNotFoundException;
import com.jovana.campbook.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestService {
    private final GuestRepository guestRepository;

    public GuestService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    public List<Guest> findAll() {
        return guestRepository.findAll();
    }

    public Guest findById(Long id) {
        return guestRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Guest with id " + id + " not found"));

    }

    public Guest create(Guest guest) {
        if (guestRepository.existsByEmail(guest.getEmail())) {
            throw new DuplicateResourceException("Guest with  email: " + guest.getEmail() + " already exists");

        }
        return guestRepository.save(guest);
    }

    public Guest update(Long id, Guest updated) {
        Guest existing = findById(id);
        boolean emailChanged = !existing.getEmail().equals(updated.getEmail());
        if (emailChanged && guestRepository.existsByEmail(updated.getEmail())) {
            throw new DuplicateResourceException("Guest with email: " + updated.getEmail() + " already exists");
        }
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setCountry(updated.getCountry());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        return guestRepository.save(existing);
    }
}
