package com.gloriane.boatiot.service;

import com.gloriane.boatiot.dto.ReadingRequest;
import com.gloriane.boatiot.dto.ReadingResponse;
import com.gloriane.boatiot.entity.Device;
import com.gloriane.boatiot.entity.Reading;
import com.gloriane.boatiot.exception.ResourceNotFoundException;
import com.gloriane.boatiot.model.DeviceStatus;
import com.gloriane.boatiot.repository.DeviceRepository;
import com.gloriane.boatiot.repository.ReadingRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReadingServiceTest {

    @Mock
    ReadingRepository readings;

    @Mock
    DeviceRepository devices;

    @InjectMocks
    ReadingService service;

    private Device device(Long id) {
        Device d = new Device();
        d.setId(id);
        d.setName("Boat A");
        d.setStatus(DeviceStatus.ONLINE);
        return d;
    }

    private Reading reading(Long id, Device device) {
        Reading r = new Reading();
        r.setId(id);
        r.setDevice(device);
        r.setMetric("temperature");
        r.setValue(22.5);
        r.setRecordedAt(Instant.now());
        return r;
    }

    @Test
    void history_returnsReadingsForDevice() {
        Device d = device(1L);
        when(devices.existsById(1L)).thenReturn(true);
        when(readings.findByDeviceIdOrderByRecordedAtDesc(1L)).thenReturn(List.of(reading(1L, d)));
        assertThat(service.history(1L)).hasSize(1);
    }

    @Test
    void history_throwsWhenDeviceNotFound() {
        when(devices.existsById(99L)).thenReturn(false);
        assertThatThrownBy(() -> service.history(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void add_savesAndReturnsReading() {
        Device d = device(1L);
        Reading saved = reading(1L, d);
        when(devices.findById(1L)).thenReturn(Optional.of(d));
        when(readings.save(any())).thenReturn(saved);
        ReadingResponse res = service.add(1L, new ReadingRequest("temperature", 22.5));
        assertThat(res.metric()).isEqualTo("temperature");
        assertThat(res.value()).isEqualTo(22.5);
    }

    @Test
    void add_throwsWhenDeviceNotFound() {
        when(devices.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.add(99L, new ReadingRequest("temperature", 22.5)))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
