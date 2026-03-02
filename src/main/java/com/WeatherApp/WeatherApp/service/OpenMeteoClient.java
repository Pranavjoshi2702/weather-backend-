package com.WeatherApp.WeatherApp.service;

import com.WeatherApp.WeatherApp.dto.OpenMeteoResponseDto;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class OpenMeteoClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public OpenMeteoResponseDto fetchWeather(Double lat, Double lon) {
        String url = "https://api.open-meteo.com/v1/forecast"
                + "?latitude=" + lat
                + "&longitude=" + lon
                + "&hourly=temperature_2m,relative_humidity_2m"
                + "&daily=temperature_2m_max,temperature_2m_min"
                + "&timezone=auto";
        return restTemplate.getForObject(url, OpenMeteoResponseDto.class);
    }
}
