package com.example.device.dto;

import com.example.device.constant.DeviceState;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "Device",
        description = "Schema to hold device information"
)
public class DeviceDto {

    @NotEmpty(message = "Name can not be null or empty")
    @Size(min=5, max=30, message ="The length of the device name should be between 5 and 30")
    @Schema(
            description = "Device name", example = "Mobile"
    )
    private String name;
    @NotEmpty(message = "Brand can not be null or empty")
    @Size(min=5, max=30, message ="The length of the device Brand should be between 5 and 30")
    @Schema(
            description = "Device brand", example = "SAMSUNG"
    )
    private String brand;
    @NotNull(message = "Device state must be provided")
    @Schema(
            description = "Device state", example = "IN_USE"
    )
    private DeviceState deviceState;
}
