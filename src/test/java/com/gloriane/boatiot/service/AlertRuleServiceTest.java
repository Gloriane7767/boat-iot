package com.gloriane.boatiot.service;

import com.gloriane.boatiot.dto.AlertRuleRequest;
import com.gloriane.boatiot.dto.AlertRuleResponse;
import com.gloriane.boatiot.entity.AlertRule;
import com.gloriane.boatiot.entity.Device;
import com.gloriane.boatiot.exception.ResourceNotFoundException;
import com.gloriane.boatiot.model.DeviceStatus;
import com.gloriane.boatiot.model.Operator;
import com.gloriane.boatiot.repository.AlertRuleRepository;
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
class AlertRuleServiceTest {

    @Mock
    AlertRuleRepository rules;

    @Mock
    DeviceRepository devices;

    @InjectMocks
    AlertRuleService service;

    private Device device(Long id) {
        Device d = new Device();
        d.setId(id);
        d.setName("Boat A");
        d.setStatus(DeviceStatus.ONLINE);
        return d;
    }

    private AlertRule rule(Long id, Device device) {
        AlertRule r = new AlertRule();
        r.setId(id);
        r.setDevice(device);
        r.setMetric("temperature");
        r.setOperator(Operator.GREATER_THAN);
        r.setThreshold(30.0);
        return r;
    }

    @Test
    void findByDevice_returnsRules() {
        Device d = device(1L);
        when(rules.findByDeviceId(1L)).thenReturn(List.of(rule(1L, d)));
        assertThat(service.findByDevice(1L)).hasSize(1);
    }

    @Test
    void create_savesAndReturnsRule() {
        Device d = device(1L);
        AlertRule saved = rule(1L, d);
        when(devices.findById(1L)).thenReturn(Optional.of(d));
        when(rules.save(any())).thenReturn(saved);

        AlertRuleResponse res = service.create(1L, new AlertRuleRequest("temperature", Operator.GREATER_THAN, 30.0));

        assertThat(res.metric()).isEqualTo("temperature");
        assertThat(res.threshold()).isEqualTo(30.0);
    }

    @Test
    void create_throwsWhenDeviceNotFound() {
        when(devices.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.create(99L, new AlertRuleRequest("temperature", Operator.GREATER_THAN, 30.0)))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void delete_removesRule() {
        Device d = device(1L);
        AlertRule r = rule(1L, d);
        when(rules.findById(1L)).thenReturn(Optional.of(r));
        service.delete(1L);
        verify(rules).delete(r);
    }

    @Test
    void delete_throwsWhenRuleNotFound() {
        when(rules.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.delete(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
