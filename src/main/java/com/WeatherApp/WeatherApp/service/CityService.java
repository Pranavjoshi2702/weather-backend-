package com.WeatherApp.WeatherApp.service;

import com.WeatherApp.WeatherApp.dto.CityRequestDto;
import com.WeatherApp.WeatherApp.entity.City;
import com.WeatherApp.WeatherApp.exception.ResourceNotFoundException;
import com.WeatherApp.WeatherApp.repository.CityRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CityService {

    private final CityRepository repository;

    public CityService(CityRepository repository) {
        this.repository = repository;
    }

    public City create(CityRequestDto dto) {
        City city = City.builder()
                .cityName(dto.getCityName())
                .latitude(dto.getLatitude())
                .longitude(dto.getLongitude())
                .timezone(dto.getTimezone())
                .build();
        return repository.save(city);
    }

    public Page<City> getAll(String name, Double latitude, Pageable pageable) {
        if (name != null && !name.isBlank() && latitude != null) {
            return repository
                    .findByCityNameContainingIgnoreCaseAndLatitude(name, latitude, pageable);
        }
        if (name != null && !name.isBlank()) {
            return repository.findByCityNameContainingIgnoreCase(name, pageable);
        }
        if (latitude != null) {
            return repository.findByLatitude(latitude, pageable);
        }
        return repository.findAll(pageable);
    }

    public City getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("City not found with id: " + id));
    }

    public City update(Long id, CityRequestDto dto) {
        City city = getById(id);
        if (dto.getCityName() != null) city.setCityName(dto.getCityName());
        if (dto.getLatitude() != null) city.setLatitude(dto.getLatitude());
        if (dto.getLongitude() != null) city.setLongitude(dto.getLongitude());
        if (dto.getTimezone() != null) city.setTimezone(dto.getTimezone());
        return repository.save(city);
    }

    public void delete(Long id) {
        City city = getById(id);
        repository.delete(city);
    }
}
