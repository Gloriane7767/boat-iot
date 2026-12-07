package com.gloriane.boatiot.dto;

import com.gloriane.boatiot.entity.Device;
import com.gloriane.boatiot.model.DeviceStatus;
import jakarta.validation.constraints.NotBlank;

public record DeviceResponse(Long id, String name, String type, DeviceStatus status) {
    public static DeviceResponse from(Device d) {
        return new DeviceResponse(d.getId(), d.getName(), d.getType(), d.getStatus());
    }
}
