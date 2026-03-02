package com.WeatherApp.WeatherApp.controller;

import com.WeatherApp.WeatherApp.dto.CityRequestDto;
import com.WeatherApp.WeatherApp.entity.City;
import com.WeatherApp.WeatherApp.entity.DailyWeather;
import com.WeatherApp.WeatherApp.entity.HourlyWeather;
import com.WeatherApp.WeatherApp.repository.DailyWeatherRepository;
import com.WeatherApp.WeatherApp.repository.HourlyWeatherRepository;
import com.WeatherApp.WeatherApp.service.CityService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    private final CityService service;
    private final HourlyWeatherRepository hourlyRepo;
    private final DailyWeatherRepository dailyRepo;

    public CityController(
            CityService service,
            HourlyWeatherRepository hourlyRepo,
            DailyWeatherRepository dailyRepo) {
        this.service = service;
        this.hourlyRepo = hourlyRepo;
        this.dailyRepo = dailyRepo;
    }

    @PostMapping
    public City create(@RequestBody CityRequestDto dto) {
        return service.create(dto);
    }

    @GetMapping
    public Page<City> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double latitude,
            Pageable pageable
    ) {
        return service.getAll(name,latitude, pageable);
    }

    @GetMapping("/{id}")
    public City getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public City update(
            @PathVariable Long id,
            @RequestBody CityRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/{id}/hourly")
    public Page<HourlyWeather> hourly(

            @PathVariable Long id,
            @RequestParam(required = false) Double minTemp,
            @RequestParam(required = false) Double maxTemp,
            Pageable pageable
    ) {
        return hourlyRepo.findByCityIdAndTemperatureBetween(id, minTemp, maxTemp,pageable);
    }

    @GetMapping("/{id}/daily")
    public Page<DailyWeather> daily(
            @PathVariable Long id,
            @RequestParam(required = false) Double minTemp,
            @RequestParam(required = false) Double maxTemp,
            Pageable pageable
    ) {
        return dailyRepo.findByCityIdAndMaxTemperatureBetween(id,minTemp,maxTemp, pageable);
    }
}
