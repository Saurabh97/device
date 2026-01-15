package com.example.device.repository;

import com.example.device.constant.DeviceState;
import com.example.device.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {

    Optional<Device> findByNameIgnoreCaseAndBrandIgnoreCase(String name, String brand);

    List<Device> findByBrandIgnoreCase(String brand);

    List<Device> findByDeviceState(DeviceState state);
}
