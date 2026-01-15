package com.example.device.service;

import com.example.device.constant.DeviceState;
import com.example.device.dto.DeviceDto;

import java.util.List;

public interface IDeviceService {

    void createDevice(DeviceDto deviceDto);
    DeviceDto fetchSingleDevice(String deviceName, String deviceBrand);
    List<DeviceDto> fetchAllDevices();
    List<DeviceDto> fetchDeviceByBrand(String deviceBrand);
    List<DeviceDto> fetchDeviceByDeviceState(DeviceState deviceState);
    void updateDevice(String deviceName, String deviceBrand, DeviceDto updatedDeviceDto);
    void deleteDevice(String deviceName, String deviceBrand);
}
