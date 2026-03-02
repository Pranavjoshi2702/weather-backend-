package com.WeatherApp.WeatherApp.scheduler;

import com.WeatherApp.WeatherApp.repository.CityRepository;
import com.WeatherApp.WeatherApp.service.WeatherService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class WeatherCronJob {

    private final CityRepository cityRepository;
    private final WeatherService weatherService;

    public WeatherCronJob(CityRepository cityRepository, WeatherService weatherService) {
        this.cityRepository = cityRepository;
        this.weatherService = weatherService;
    }

    @Scheduled(cron = "0 0 * * * *")
    public void run() {
        cityRepository.findAll().forEach(weatherService::fetchAndSave);
    }
}
