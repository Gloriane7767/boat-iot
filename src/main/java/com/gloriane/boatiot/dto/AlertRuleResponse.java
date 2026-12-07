package com.gloriane.boatiot.dto;

import com.gloriane.boatiot.entity.AlertRule;
import com.gloriane.boatiot.model.Operator;

public record AlertRuleResponse(Long id, Long deviceId, String metric, Operator operator, double threshold) {
    public static AlertRuleResponse from(AlertRule r) {
        return new AlertRuleResponse(r.getId(), r.getDevice().getId(), r.getMetric(), r.getOperator(), r.getThreshold());
    }
}
