package com.jovana.campbook.controller;


import com.jovana.campbook.dto.GuestRequest;
import com.jovana.campbook.dto.GuestResponse;
import com.jovana.campbook.service.GuestService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestController {
    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @GetMapping
    public List<GuestResponse> getAll() {
        return guestService.findAll().stream().map((GuestResponse::from)).toList();
    }

    @GetMapping("/{id}")
    public GuestResponse getById(@PathVariable Long id) {
        return GuestResponse.from(guestService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GuestResponse create(@Valid @RequestBody GuestRequest request) {
        return GuestResponse.from(guestService.create(request.toEntity()));
    }

    @PutMapping("/{id}")
    public GuestResponse update(@PathVariable Long id, @Valid @RequestBody GuestRequest request) {
        return GuestResponse.from(guestService.update(id, request.toEntity()));
    }
}
