package com.gloriane.boatiot.repository;

import com.gloriane.boatiot.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeviceRepository extends JpaRepository<Device, Long> {
}
