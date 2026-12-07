package com.gloriane.boatiot.service;

import com.gloriane.boatiot.dto.ReadingRequest;
import com.gloriane.boatiot.dto.ReadingResponse;
import com.gloriane.boatiot.entity.Device;
import com.gloriane.boatiot.entity.Reading;
import com.gloriane.boatiot.exception.ResourceNotFoundException;
import com.gloriane.boatiot.repository.DeviceRepository;
import com.gloriane.boatiot.repository.ReadingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReadingService {

    private final ReadingRepository readings;
    private final DeviceRepository devices;

    public List<ReadingResponse> history(Long deviceId) {
        if (!devices.existsById(deviceId)) {
            throw new ResourceNotFoundException("Device " + deviceId + " not found");
        }
        return readings.findByDeviceIdOrderByRecordedAtDesc(deviceId)
                .stream().map(ReadingResponse::from).toList();
    }

    public ReadingResponse add(Long deviceId, ReadingRequest req) {
        Device device = devices.findById(deviceId)
                .orElseThrow(() -> new ResourceNotFoundException("Device " + deviceId + " not found"));
        Reading r = new Reading();
        r.setDevice(device);
        r.setMetric(req.metric());
        r.setValue(req.value());
        return ReadingResponse.from(readings.save(r));
    }
}