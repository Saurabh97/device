package com.example.device.mapper;

import com.example.device.dto.DeviceDto;
import com.example.device.entity.Device;

public class DeviceMapper {

    private DeviceMapper() {
        // utility class
    }

    public static DeviceDto mapToDeviceDto(Device device) {
        if (device == null) {
            return null;
        }

        DeviceDto dto = new DeviceDto();
        dto.setName(device.getName());
        dto.setBrand(device.getBrand());
        dto.setDeviceState(device.getDeviceState());
        return dto;
    }

    public static Device mapToDevice(DeviceDto dto) {
        if (dto == null) {
            return null;
        }

        Device device = new Device();
        device.setName(dto.getName());
        device.setBrand(dto.getBrand());
        device.setDeviceState(dto.getDeviceState());

        return device;
    }

    public static void updateEntity(DeviceDto dto, Device device) {
        // used for PUT / PATCH
        device.setName(dto.getName());
        device.setBrand(dto.getBrand());
        device.setDeviceState(dto.getDeviceState());
    }
}

