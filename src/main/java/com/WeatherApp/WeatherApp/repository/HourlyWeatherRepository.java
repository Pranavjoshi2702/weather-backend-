package com.WeatherApp.WeatherApp.repository;

import com.WeatherApp.WeatherApp.entity.HourlyWeather;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HourlyWeatherRepository extends JpaRepository<HourlyWeather, Long> {

    Page<HourlyWeather> findByCityId(Long cityId, Pageable pageable);

    Page<HourlyWeather> findByCityIdAndTemperatureBetween(
            Long cityId,
            Double minTemp,
            Double maxTemp,
            Pageable pageable
    );
}
