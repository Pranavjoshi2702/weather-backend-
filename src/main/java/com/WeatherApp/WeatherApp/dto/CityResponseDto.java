package com.WeatherApp.WeatherApp.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CityResponseDto {
    private Long id;
    private String cityName;
    private Double latitude;
    private Double longitude;
    private String timezone;
}
