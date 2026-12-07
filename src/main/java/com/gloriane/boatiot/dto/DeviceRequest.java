package com.gloriane.boatiot.dto;

import jakarta.validation.constraints.NotBlank;

public record DeviceRequest(
       @NotBlank(message = "Name is required") String name,
       String type) {}


