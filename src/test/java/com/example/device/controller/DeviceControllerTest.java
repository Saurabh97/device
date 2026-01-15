package com.example.device.controller;

import com.example.device.constant.DeviceState;
import com.example.device.dto.DeviceDto;
import com.example.device.exception.DeviceInUseException;
import com.example.device.exception.DeviceNotFoundException;
import com.example.device.service.IDeviceService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = DeviceController.class,
        excludeAutoConfiguration = {
                HibernateJpaAutoConfiguration.class,
                JpaRepositoriesAutoConfiguration.class
        }
)
@ActiveProfiles("test")
class DeviceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IDeviceService deviceService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateDevice() throws Exception {
        DeviceDto dto = new DeviceDto();
        dto.setName("Samsung Mobile");
        dto.setBrand("Samsung Brand");
        dto.setDeviceState(DeviceState.AVAILABLE);

        mockMvc.perform(
                        post("/devices/create")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(dto))
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.statusCode").value("SUCCESS"))
                .andExpect(jsonPath("$.statusMsg").value("Device created successfully"));
    }
    @Test
    void shouldFailWhenNameTooShort() throws Exception {

        String json = """
        {
          "name": "Sam",
          "brand": "Samsung Brand",
          "deviceState": "AVAILABLE"
        }
        """;

        mockMvc.perform(post("/devices/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name")
                        .value("The length of the device name should be between 5 and 30"));
    }
    @Test
    void shouldFetchAllDevices() throws Exception {

        DeviceDto d1 = new DeviceDto();
        d1.setName("Samsung Mobile");
        d1.setBrand("Samsung");
        d1.setDeviceState(DeviceState.AVAILABLE);

        DeviceDto d2 = new DeviceDto();
        d2.setName("iPhone");
        d2.setBrand("Apple");
        d2.setDeviceState(DeviceState.AVAILABLE);

        when(deviceService.fetchAllDevices())
                .thenReturn(List.of(d1, d2));

        mockMvc.perform(get("/devices/alldevices"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Samsung Mobile"))
                .andExpect(jsonPath("$[0].brand").value("Samsung"))
                .andExpect(jsonPath("$[0].deviceState").value("AVAILABLE"))
                .andExpect(jsonPath("$[1].name").value("iPhone"))
                .andExpect(jsonPath("$[1].brand").value("Apple"))
                .andExpect(jsonPath("$[1].deviceState").value("AVAILABLE"));
    }


    @Test
    void shouldReturn404WhenDeviceNotFound() throws Exception {

        when(deviceService.fetchSingleDevice("Iphone", "Apple"))
                .thenThrow(new DeviceNotFoundException("Device not found"));

        mockMvc.perform(get("/devices/fetchsingledevice")
                        .param("name", "Iphone")
                        .param("brand", "Apple"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"))
                .andExpect(jsonPath("$.errorMessage").value("Device not found"));
    }

    @Test
    void shouldUpdateDeviceSuccessfully() throws Exception {

        DeviceDto updatedDto = new DeviceDto();
        updatedDto.setName("Samsung Mobile Pro");
        updatedDto.setBrand("Samsung Brand");
        updatedDto.setDeviceState(DeviceState.AVAILABLE);

        doNothing().when(deviceService)
                .updateDevice(
                        eq("Samsung Mobile"),
                        eq("Samsung Brand"),
                        any(DeviceDto.class)
                );

        mockMvc.perform(put("/devices/updatedevice")
                        .param("name", "Samsung Mobile")
                        .param("brand", "Samsung Brand")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statusCode").value("UPDATED"))
                .andExpect(jsonPath("$.statusMsg")
                        .value("Device updated successfully"));
    }

    @Test
    void shouldFailUpdateWhenDeviceNotFound() throws Exception {

        DeviceDto updatedDto = new DeviceDto();
        updatedDto.setName("Nokia X");
        updatedDto.setBrand("Nokia Brand");
        updatedDto.setDeviceState(DeviceState.AVAILABLE);

        doThrow(new DeviceNotFoundException("Device not found"))
                .when(deviceService)
                .updateDevice(eq("Nokia"), eq("Nokia Brand"), any(DeviceDto.class));

        mockMvc.perform(put("/devices/updatedevice")
                        .param("name", "Nokia")
                        .param("brand", "Nokia Brand")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedDto)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOT_FOUND"))
                .andExpect(jsonPath("$.errorMessage").value("Device not found"));
    }


    @Test
    void shouldDeleteDeviceSuccessfully() throws Exception {

        doNothing().when(deviceService)
                .deleteDevice("Samsung Mobile", "Samsung Brand");

        mockMvc.perform(delete("/devices/delete")
                        .param("name", "Samsung Mobile")
                        .param("brand", "Samsung Brand"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statusCode").value("DELETED"))
                .andExpect(jsonPath("$.statusMsg")
                        .value("Device deleted successfully"));
    }
    @Test
    void shouldFailDeleteWhenDeviceInUse() throws Exception {

        doThrow(new DeviceInUseException("Cannot Delete device when it is in use"))
                .when(deviceService)
                .deleteDevice("Samsung Mobile", "Samsung Brand");

        mockMvc.perform(delete("/devices/delete")
                        .param("name", "Samsung Mobile")
                        .param("brand", "Samsung Brand"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("BAD_REQUEST"))
                .andExpect(jsonPath("$.errorMessage")
                        .value("Cannot Delete device when it is in use"));
    }


}
