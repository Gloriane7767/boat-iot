package com.gloriane.boatiot.service;

import com.gloriane.boatiot.dto.AlertRuleRequest;
import com.gloriane.boatiot.dto.AlertRuleResponse;
import com.gloriane.boatiot.entity.AlertRule;
import com.gloriane.boatiot.entity.Device;
import com.gloriane.boatiot.exception.ResourceNotFoundException;
import com.gloriane.boatiot.repository.AlertRuleRepository;
import com.gloriane.boatiot.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlertRuleService {

    private final AlertRuleRepository rules;
    private final DeviceRepository devices;

    public List<AlertRuleResponse> findByDevice(Long deviceId) {
        return rules.findByDeviceId(deviceId).stream().map(AlertRuleResponse::from).toList();
    }

    public AlertRuleResponse create(Long deviceId, AlertRuleRequest req) {
        Device device = devices.findById(deviceId)
                .orElseThrow(() -> new ResourceNotFoundException("Device " + deviceId + " not found"));
        AlertRule rule = new AlertRule();
        rule.setDevice(device);
        rule.setMetric(req.metric());
        rule.setOperator(req.operator());
        rule.setThreshold(req.threshold());
        return AlertRuleResponse.from(rules.save(rule));
    }

    public void delete(Long ruleId) {
        AlertRule rule = rules.findById(ruleId)
                .orElseThrow(() -> new ResourceNotFoundException("Rule " + ruleId + " not found"));
        rules.delete(rule);
    }
}
