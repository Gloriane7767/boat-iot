package com.gloriane.boatiot.service;

import com.gloriane.boatiot.dto.DeviceRequest;
import com.gloriane.boatiot.dto.DeviceResponse;
import com.gloriane.boatiot.entity.Device;
import com.gloriane.boatiot.exception.ResourceNotFoundException;
import com.gloriane.boatiot.model.DeviceStatus;
import com.gloriane.boatiot.repository.DeviceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeviceServiceTest {

    @Mock
    DeviceRepository devices;

    @InjectMocks
    DeviceService service;

    private Device device(Long id, String name) {
        Device d = new Device();
        d.setId(id);
        d.setName(name);
        d.setType("sensor");
        d.setStatus(DeviceStatus.ONLINE);
        return d;
    }

    @Test
    void findAll_returnsAllDevices() {
        when(devices.findAll()).thenReturn(List.of(device(1L, "Boat A"), device(2L, "Boat B")));
        assertThat(service.findAll()).hasSize(2);
    }

    @Test
    void findById_returnsDevice() {
        when(devices.findById(1L)).thenReturn(Optional.of(device(1L, "Boat A")));
        DeviceResponse res = service.findById(1L);
        assertThat(res.name()).isEqualTo("Boat A");
    }

    @Test
    void findById_throwsWhenNotFound() {
        when(devices.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void create_savesAndReturnsDevice() {
        Device saved = device(1L, "New Boat");
        when(devices.save(any())).thenReturn(saved);
        DeviceResponse res = service.create(new DeviceRequest("New Boat", "sensor"));
        assertThat(res.name()).isEqualTo("New Boat");
        verify(devices).save(any());
    }

    @Test
    void delete_throwsWhenNotFound() {
        when(devices.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.delete(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
