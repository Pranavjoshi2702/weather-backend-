package com.WeatherApp.WeatherApp.dto;

import lombok.Data;
import java.util.List;

@Data
public class OpenMeteoResponseDto {

    private Hourly hourly;
    private Daily daily;

    @Data
    public static class Hourly {
        private List<String> time;
        private List<Double> temperature_2m;
        private List<Double> relative_humidity_2m;
    }

    @Data
    public static class Daily {
        private List<String> time;
        private List<Double> temperature_2m_min;
        private List<Double> temperature_2m_max;
    }
}
