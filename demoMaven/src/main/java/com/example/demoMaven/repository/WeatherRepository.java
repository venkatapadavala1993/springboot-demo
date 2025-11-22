package com.example.demoMaven.repository;

import com.example.demoMaven.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherRepository extends JpaRepository<WeatherData, Long> {
}
