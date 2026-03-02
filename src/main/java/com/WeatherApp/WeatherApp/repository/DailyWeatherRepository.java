package com.WeatherApp.WeatherApp.repository;

import com.WeatherApp.WeatherApp.entity.DailyWeather;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DailyWeatherRepository extends JpaRepository<DailyWeather, Long> {

    Page<DailyWeather> findByCityId(Long cityId, Pageable pageable);

    Page<DailyWeather> findByCityIdAndMaxTemperatureBetween(
            Long cityId,
            Double minTemp,
            Double maxTemp,
            Pageable pageable
    );
}
