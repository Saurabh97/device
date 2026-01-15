package com.example.device.controller;

import com.example.device.constant.DeviceState;
import com.example.device.dto.DeviceDto;
import com.example.device.dto.ErrorResponseDto;
import com.example.device.dto.ResponseDto;
import com.example.device.service.IDeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "CRUD REST APIs for Devices",
        description = "CRUD REST APIs in Device to CREATE, UPDATE, FETCH AND DELETE device details"
)
@RestController
@AllArgsConstructor
@RequestMapping(path="/devices",produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
public class DeviceController {

    private final IDeviceService deviceService;
    @Operation(
            summary = "Create device REST API",
            description = "REST API to create new device"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "SUCCESS",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "ERROR",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createDevice(@Valid @RequestBody DeviceDto device){
        deviceService.createDevice(device);
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto("SUCCESS","Device created successfully"));
    }
    @Operation(
            summary = "Fetch single device REST API",
            description = "REST API to fetch single device"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "SUCCESS",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "ERROR",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/fetchsingledevice")
    public ResponseEntity<DeviceDto> fetchSingleDevice(@Valid @RequestParam String name, @Valid @RequestParam String brand){
        DeviceDto deviceDto = deviceService.fetchSingleDevice(name,brand);
        return  ResponseEntity
                .status(HttpStatus.OK)
                .body(deviceDto);
    }
    @Operation(
            summary = "Fetch all devices REST API",
            description = "REST API to fetch all devices"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "SUCCESS",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "ERROR",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/alldevices")
    public ResponseEntity<List<DeviceDto>> fetchAllDevices(){
        List<DeviceDto> devicesDto = deviceService.fetchAllDevices();
        return  ResponseEntity
                .status(HttpStatus.OK)
                .body(devicesDto);
    }
    @Operation(
            summary = "Fetch devices by brand REST API",
            description = "REST API to fetch all devices by brand"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "SUCCESS",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "ERROR",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/bybrand")
    public ResponseEntity<List<DeviceDto>> fetchDeviceByBrand(@Valid @RequestParam String brand){
        List<DeviceDto> devicesDto = deviceService.fetchDeviceByBrand(brand);
        return  ResponseEntity
                .status(HttpStatus.OK)
                .body(devicesDto);
    }
    @Operation(
            summary = "Fetch all device by state REST API",
            description = "REST API to fetch all device by state"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "SUCCESS",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "ERROR",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/devicestate")
    public ResponseEntity<List<DeviceDto>> fetchDeviceByDeviceState(@Valid @RequestParam DeviceState state){
        List<DeviceDto> devicesDto = deviceService.fetchDeviceByDeviceState(state);
        return  ResponseEntity
                .status(HttpStatus.OK)
                .body(devicesDto);
    }
    @Operation(
            summary = "Update single device REST API",
            description = "REST API to update single device"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "SUCCESS",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "ERROR",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @PutMapping("/updatedevice")
    public ResponseEntity<ResponseDto> updateDevice(@Valid @RequestParam String name, @Valid @RequestParam String brand,@Valid @RequestBody DeviceDto deviceDto){
        deviceService.updateDevice(name,brand,deviceDto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseDto("UPDATED","Device updated successfully"));
    }
    @Operation(
            summary = "Delete single device REST API",
            description = "REST API to delete single device"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "SUCCESS",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "ERROR",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteDevice(@Valid @RequestParam String name, @Valid @RequestParam String brand){
        deviceService.deleteDevice(name,brand);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ResponseDto("DELETED","Device deleted successfully"));
    }
}
