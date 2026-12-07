package com.gloriane.boatiot.repository;

import com.gloriane.boatiot.entity.Reading;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReadingRepository extends JpaRepository<Reading, Long> {
    List<Reading> findByDeviceIdOrderByRecordedAtDesc(Long deviceId); // This are derived queries. Spring reads the method name and writes the SQL for you.
}
