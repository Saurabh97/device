package com.example.device.service;

import com.example.device.constant.DeviceState;
import com.example.device.dto.DeviceDto;
import com.example.device.entity.Device;
import com.example.device.exception.DeviceNotFoundException;
import com.example.device.exception.DeviceInUseException;
import com.example.device.exception.DeviceAlreadyExistsException;
import com.example.device.repository.DeviceRepository;
import com.example.device.service.impl.DeviceServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeviceServiceImplTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private DeviceServiceImpl deviceService;


    @Test
    void shouldCreateDeviceSuccessfully() {
        DeviceDto dto = new DeviceDto();
        dto.setName("OfficePrinter01");
        dto.setBrand("HPEnterprise");
        dto.setDeviceState(DeviceState.AVAILABLE);

        when(deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(
                "OfficePrinter01", "HPEnterprise"))
                .thenReturn(Optional.empty());

        deviceService.createDevice(dto);

        verify(deviceRepository).save(any(Device.class));
    }

    @Test
    void shouldThrowExceptionWhenDeviceAlreadyExists() {
        Device existing = new Device();
        existing.setName("OfficePrinter01");
        existing.setBrand("HPEnterprise");

        DeviceDto dto = new DeviceDto();
        dto.setName("OfficePrinter01");
        dto.setBrand("HPEnterprise");
        dto.setDeviceState(DeviceState.AVAILABLE);

        when(deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(
                "OfficePrinter01", "HPEnterprise"))
                .thenReturn(Optional.of(existing));

        assertThrows(
                DeviceAlreadyExistsException.class,
                () -> deviceService.createDevice(dto)
        );

        verify(deviceRepository, never()).save(any());
    }


    @Test
    void shouldFetchSingleDeviceSuccessfully() {
        Device device = new Device();
        device.setName("Laptop01");
        device.setBrand("Dell");
        device.setDeviceState(DeviceState.AVAILABLE);

        when(deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(
                "Laptop01", "Dell"))
                .thenReturn(Optional.of(device));

        DeviceDto result =
                deviceService.fetchSingleDevice("Laptop01", "Dell");

        assertNotNull(result);
        assertEquals("Laptop01", result.getName());
        assertEquals("Dell", result.getBrand());
    }

    @Test
    void shouldThrowExceptionWhenFetchingNonExistingDevice() {
        when(deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(
                "Unknown", "Brand"))
                .thenReturn(Optional.empty());

        assertThrows(
                DeviceNotFoundException.class,
                () -> deviceService.fetchSingleDevice("Unknown", "Brand")
        );
    }


    @Test
    void shouldFetchAllDevices() {
        when(deviceRepository.findAll())
                .thenReturn(List.of(new Device(), new Device()));

        List<DeviceDto> result = deviceService.fetchAllDevices();

        assertEquals(2, result.size());
    }


    @Test
    void shouldFetchDevicesByBrand() {
        when(deviceRepository.findByBrandIgnoreCase("Apple"))
                .thenReturn(List.of(new Device(), new Device()));

        List<DeviceDto> result =
                deviceService.fetchDeviceByBrand("Apple");

        assertEquals(2, result.size());
    }


    @Test
    void shouldFetchDevicesByState() {
        when(deviceRepository.findByDeviceState(DeviceState.AVAILABLE))
                .thenReturn(List.of(new Device()));

        List<DeviceDto> result =
                deviceService.fetchDeviceByDeviceState(DeviceState.AVAILABLE);

        assertEquals(1, result.size());
    }


    @Test
    void shouldUpdateDeviceSuccessfully() {
        Device existing = new Device();
        existing.setName("Router01");
        existing.setBrand("Cisco");
        existing.setDeviceState(DeviceState.AVAILABLE);

        DeviceDto updateDto = new DeviceDto();
        updateDto.setName("Router02");
        updateDto.setBrand("Cisco");
        updateDto.setDeviceState(DeviceState.IN_USE);

        when(deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(
                "Router01", "Cisco"))
                .thenReturn(Optional.of(existing));

        deviceService.updateDevice("Router01", "Cisco", updateDto);

        verify(deviceRepository).save(existing);
        assertEquals("Router02", existing.getName());
        assertEquals(DeviceState.IN_USE, existing.getDeviceState());
    }

    @Test
    void shouldFailUpdateWhenDeviceNotFound() {
        DeviceDto dto = new DeviceDto();
        dto.setName("NewDevice");
        dto.setBrand("Brand");
        dto.setDeviceState(DeviceState.AVAILABLE);

        when(deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(
                "Old", "Brand"))
                .thenReturn(Optional.empty());

        assertThrows(
                DeviceNotFoundException.class,
                () -> deviceService.updateDevice("Old", "Brand", dto)
        );
    }


    @Test
    void shouldDeleteDeviceSuccessfully() {
        Device device = new Device();
        device.setDeviceState(DeviceState.AVAILABLE);

        when(deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(
                "Tablet01", "Samsung"))
                .thenReturn(Optional.of(device));

        deviceService.deleteDevice("Tablet01", "Samsung");

        verify(deviceRepository).delete(device);
    }

    @Test
    void shouldFailDeleteWhenDeviceInUse() {
        Device device = new Device();
        device.setDeviceState(DeviceState.IN_USE);

        when(deviceRepository.findByNameIgnoreCaseAndBrandIgnoreCase(
                "Tablet01", "Samsung"))
                .thenReturn(Optional.of(device));

        assertThrows(
                DeviceInUseException.class,
                () -> deviceService.deleteDevice("Tablet01", "Samsung")
        );

        verify(deviceRepository, never()).delete(any());
    }
}


