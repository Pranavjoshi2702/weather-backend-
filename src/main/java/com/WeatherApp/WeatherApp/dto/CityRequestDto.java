package com.WeatherApp.WeatherApp.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CityRequestDto {

    @NotNull
    private String cityName;

    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;

    @NotNull
    private String timezone;
}
