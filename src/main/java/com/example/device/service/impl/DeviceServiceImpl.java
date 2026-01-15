package com.example.device.service.impl;

import com.example.device.constant.DeviceState;
import com.example.device.dto.DeviceDto;
import com.example.device.entity.Device;
import com.example.device.exception.DeviceAlreadyExistsException;
import com.example.device.exception.DeviceInUseException;
import com.example.device.exception.DeviceNotFoundException;
import com.example.device.mapper.DeviceMapper;
import com.example.device.repository.DeviceRepository;
import com.example.device.service.IDeviceService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class DeviceServiceImpl implements IDeviceService {

    private DeviceRepository deviceRepository;

    @Override
    public void createDevice(DeviceDto deviceDto) {
        Device device = DeviceMapper.mapToDevice(deviceDto);
        Optional<Device> deviceOptional = deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(device.getName(), device.getBrand());
        if (deviceOptional.isPresent()) {
            throw new DeviceAlreadyExistsException("Device already exists with name " + device.getName()+" and brand "+device.getBrand());
        }
        deviceRepository.save(device);
    }

    @Override
    public DeviceDto fetchSingleDevice(String deviceName, String deviceBrand) {
        Device device = deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(deviceName, deviceBrand).orElseThrow(
                () ->new DeviceNotFoundException("Device not found with name " + deviceName + " and brand " + deviceBrand)
                );
        return DeviceMapper.mapToDeviceDto(device);
    }

    @Override
    public List<DeviceDto> fetchAllDevices() {
        List<Device> devices = deviceRepository.findAll();
        if (devices.isEmpty()) {
            throw new DeviceNotFoundException("No Device found");
        }
        return devices.stream()
                .map(DeviceMapper::mapToDeviceDto)
                .toList();
    }

    @Override
    public List<DeviceDto> fetchDeviceByBrand(String deviceBrand) {
        List<Device> devices=deviceRepository.findByBrandIgnoreCase(deviceBrand);
        if (devices.isEmpty()) {
            throw new DeviceNotFoundException("Device not found with brand " + deviceBrand);
        }
        return devices.stream()
                .map(DeviceMapper::mapToDeviceDto)
                .toList();
    }

    @Override
    public List<DeviceDto> fetchDeviceByDeviceState(DeviceState deviceState) {
        List<Device> devices = deviceRepository.findByDeviceState(deviceState);
        if (devices.isEmpty()) {
            throw new DeviceNotFoundException("Device not found with device state " + deviceState);
        }
        return devices.stream()
                .map(DeviceMapper::mapToDeviceDto)
                .toList();
    }

    @Override
    public void updateDevice(String deviceName, String deviceBrand, DeviceDto updatedDto) {
        Device device = deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(deviceName, deviceBrand).orElseThrow(
                () ->new DeviceNotFoundException("Device not found with name " + deviceName + " and brand " + deviceBrand)
                );

        if (device.getDeviceState() == DeviceState.IN_USE) {
            throw new DeviceInUseException("Cannot update name or brand when device is in use");
        }

        DeviceMapper.updateEntity(updatedDto, device);
        deviceRepository.save(device);
    }


    @Override
    public void deleteDevice(String deviceName, String deviceBrand) {
        Device device = deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(deviceName, deviceBrand).orElseThrow(
                () ->new DeviceNotFoundException("Device not found with name " + deviceName + " and brand " + deviceBrand)
        );

        if (device.getDeviceState() == DeviceState.IN_USE) {
            throw new DeviceInUseException("Cannot delete device because it is currently in use");
        }
        deviceRepository.delete(device);
    }
}
