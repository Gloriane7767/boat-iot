package com.gloriane.boatiot.controller;

import com.gloriane.boatiot.dto.DeviceRequest;
import com.gloriane.boatiot.dto.DeviceResponse;
import com.gloriane.boatiot.service.DeviceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController        // marks this as a REST API class, automatically converts return values to JSON
@RequestMapping("/api/devices")  // all endpoints in this class start with /api/devices
@RequiredArgsConstructor         // Lombok generates the constructor that injects DeviceService

public class DeviceController {

    private final DeviceService service;

    @GetMapping
    public List<DeviceResponse> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public DeviceResponse one(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DeviceResponse create(@Valid @RequestBody DeviceRequest req) {
        return service.create(req);
    }

    @PutMapping("/{id}")
    public DeviceResponse update(@PathVariable Long id, @Valid @RequestBody DeviceRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

