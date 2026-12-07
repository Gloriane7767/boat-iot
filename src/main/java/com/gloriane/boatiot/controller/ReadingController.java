package com.gloriane.boatiot.controller;

import com.gloriane.boatiot.dto.ReadingRequest;
import com.gloriane.boatiot.dto.ReadingResponse;
import com.gloriane.boatiot.service.ReadingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices/{deviceId}/readings")
@RequiredArgsConstructor
public class ReadingController {

    private final ReadingService service;

    @GetMapping
    public List<ReadingResponse> history(@PathVariable Long deviceId) {
        return service.history(deviceId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReadingResponse add(@PathVariable Long deviceId, @Valid @RequestBody ReadingRequest req) {
        return service.add(deviceId, req);
    }
}
