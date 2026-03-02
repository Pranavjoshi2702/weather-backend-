package com.WeatherApp.WeatherApp.repository;

import com.WeatherApp.WeatherApp.entity.City;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepository extends JpaRepository<City, Long> {

    Page<City> findByCityNameContainingIgnoreCase(String cityName, Pageable pageable);

    Page<City> findByLatitude(Double latitude, Pageable pageable);

    Page<City> findByCityNameContainingIgnoreCaseAndLatitude(
            String cityName,
            Double latitude,
            Pageable pageable
    );
}
