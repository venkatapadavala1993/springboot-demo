package com.example.demoMaven.service;

import com.example.demoMaven.entity.WeatherData;
import com.example.demoMaven.repository.WeatherRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepository repository;

    private final String API_KEY = "956caf189305c92fb174abb2e8d8883a";

    public WeatherData fetchAndSaveWeather(String city) {
        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + API_KEY + "&units=metric";

        RestTemplate restTemplate = new RestTemplate();
        var response = restTemplate.getForObject(url, Map.class);

        // Extract data
        String description = ((Map)((List)response.get("weather")).get(0)).get("description").toString();
        double temp = ((Map)response.get("main")).get("temp") instanceof Number
                ? ((Number)((Map)response.get("main")).get("temp")).doubleValue()
                : 0.0;

        WeatherData data = new WeatherData();
        data.setCity(city);
        data.setDescription(description);
        data.setTemperature(temp);

        return repository.save(data);
    }

    public List<WeatherData> getAllWeather() {
        return repository.findAll();
    }
}
