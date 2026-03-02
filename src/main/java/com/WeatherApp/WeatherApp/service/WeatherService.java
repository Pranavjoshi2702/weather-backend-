package com.WeatherApp.WeatherApp.service;

import com.WeatherApp.WeatherApp.dto.OpenMeteoResponseDto;
import com.WeatherApp.WeatherApp.entity.City;
import com.WeatherApp.WeatherApp.entity.DailyWeather;
import com.WeatherApp.WeatherApp.entity.HourlyWeather;
import com.WeatherApp.WeatherApp.repository.DailyWeatherRepository;
import com.WeatherApp.WeatherApp.repository.HourlyWeatherRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class WeatherService {

    private final OpenMeteoClient client;
    private final HourlyWeatherRepository hourlyRepo;
    private final DailyWeatherRepository dailyRepo;

    public WeatherService(OpenMeteoClient client,
                          HourlyWeatherRepository hourlyRepo,
                          DailyWeatherRepository dailyRepo) {
        this.client = client;
        this.hourlyRepo = hourlyRepo;
        this.dailyRepo = dailyRepo;
    }

    public void fetchAndSave(City city) {
        OpenMeteoResponseDto data = client.fetchWeather(city.getLatitude(), city.getLongitude());

        for (int i = 0; i < data.getHourly().getTime().size(); i++) {
            hourlyRepo.save(HourlyWeather.builder()
                    .city(city)
                    .time(LocalDateTime.parse(data.getHourly().getTime().get(i)))
                    .temperature(data.getHourly().getTemperature_2m().get(i))
                    .humidity(data.getHourly().getRelative_humidity_2m().get(i))
                    .build());
        }

        for (int i = 0; i < data.getDaily().getTime().size(); i++) {
            dailyRepo.save(DailyWeather.builder()
                    .city(city)
                    .date(LocalDate.parse(data.getDaily().getTime().get(i)))
                    .minTemperature(data.getDaily().getTemperature_2m_min().get(i))
                    .maxTemperature(data.getDaily().getTemperature_2m_max().get(i))
                    .build());
        }
    }

    public Page<HourlyWeather> getHourlyWeather(
            Long cityId,
            Double minTemp,
            Double maxTemp,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        if (minTemp != null && maxTemp != null) {
            return hourlyRepo.findByCityIdAndTemperatureBetween(
                    cityId, minTemp, maxTemp, pageable
            );
        }

        return hourlyRepo.findByCityId(cityId, pageable);
    }

    public Page<DailyWeather> getDailyWeather(
            Long cityId,
            Double minTemp,
            Double maxTemp,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        if (minTemp != null && maxTemp != null) {
            return dailyRepo.findByCityIdAndMaxTemperatureBetween(
                    cityId, minTemp, maxTemp, pageable
            );
        }

        return dailyRepo.findByCityId(cityId, pageable);
    }
}



