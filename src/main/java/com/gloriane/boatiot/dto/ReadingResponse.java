package com.gloriane.boatiot.dto;

import com.gloriane.boatiot.entity.Reading;

import java.time.Instant;

public record ReadingResponse(Long id, String metric, double value, Instant recordedAt) {
    public static ReadingResponse from(Reading r) {
        return new ReadingResponse(r.getId(), r.getMetric(), r.getValue(), r.getRecordedAt());
    }
}
