package com.example.demoMaven.controller;

import com.example.demoMaven.entity.WeatherData;
import com.example.demoMaven.service.WeatherService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService service;

    @GetMapping("/fetch/{city}")
    public WeatherData fetchWeather(@PathVariable String city) {
        return service.fetchAndSaveWeather(city);
    }

    @GetMapping("/all")
    public List<WeatherData> getAllWeather() {
        return service.getAllWeather();
    }
}
