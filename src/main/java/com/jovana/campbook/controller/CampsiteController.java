package com.jovana.campbook.controller;

import com.jovana.campbook.dto.CampsiteRequest;
import com.jovana.campbook.dto.CampsiteResponse;
import com.jovana.campbook.service.CampsiteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campsites")
public class CampsiteController {
    private final CampsiteService campsiteService;

    public CampsiteController(CampsiteService campsiteService) {
        this.campsiteService = campsiteService;
    }

    @GetMapping
    public List<CampsiteResponse> getAll() {
        return campsiteService.findAll().stream().map((CampsiteResponse::from)).toList();
    }

    @GetMapping("/{id}")
    public CampsiteResponse getById(@PathVariable Long id) {
        return CampsiteResponse.from(campsiteService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CampsiteResponse create(@Valid @RequestBody CampsiteRequest request) {
        return CampsiteResponse.from(campsiteService.create(request.toEntity()));
    }

    @PutMapping("/{id}")
    public CampsiteResponse update(@PathVariable Long id, @Valid @RequestBody CampsiteRequest request) {
        return CampsiteResponse.from(campsiteService.update(id, request.toEntity()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivate(@PathVariable Long id) {
        campsiteService.deactivate(id);
    }
}
