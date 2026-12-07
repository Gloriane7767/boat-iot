package com.gloriane.boatiot.repository;

import com.gloriane.boatiot.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlertRepository extends JpaRepository<Alert, Long> {

}
