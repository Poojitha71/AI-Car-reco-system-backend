package com.poojitha.carshortlist.repository;


import com.poojitha.carshortlist.model.Car;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Component
public class CarDataLoader {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<Car> loadCars() {

        try (InputStream inputStream =
                     new ClassPathResource("cars.json").getInputStream()) {

            return objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<Car>>() {}
            );

        } catch (IOException e) {
            throw new RuntimeException("Failed to load cars.json", e);
        }
    }
}
