package com.gloriane.boatiot.repository;

import com.gloriane.boatiot.entity.AlertRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlertRuleRepository extends JpaRepository<AlertRule, Long> {
    List<AlertRule> findByDeviceId(Long deviceId);
}
