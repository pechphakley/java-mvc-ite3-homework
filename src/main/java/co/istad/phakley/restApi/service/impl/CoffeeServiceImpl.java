package co.istad.phakley.restApi.service.impl;

import co.istad.phakley.restApi.domain.Coffee;
import co.istad.phakley.restApi.dto.CoffeeResponse;
import co.istad.phakley.restApi.repository.CoffeeRepository;
import co.istad.phakley.restApi.service.CoffeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoffeeServiceImpl implements CoffeeService {

    private final CoffeeRepository coffeeRepository;

    public CoffeeServiceImpl(CoffeeRepository coffeeRepository) {
        this.coffeeRepository = coffeeRepository;
    }

    @Override
    public List<CoffeeResponse> getCoffee() {
        List<Coffee> coffees = coffeeRepository.beanCoffee();
        return coffees.stream()
                .map(coffee -> new CoffeeResponse(
                        coffee.getId(),      // Add ID to the response
                        coffee.getName(),
                        coffee.getPrice(),   // Add price to the response
                        coffee.getDescription()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public CoffeeResponse getCoffeeById(Integer id) {
        Coffee coffee = coffeeRepository.findById(id);
        if (coffee != null) {
            return new CoffeeResponse(
                    coffee.getId(),
                    coffee.getName(),
                    coffee.getPrice(),
                    coffee.getDescription()
            );
        }
        return null; // Or throw a custom exception
    }

    @Override
    public List<CoffeeResponse> getCoffeeByPrice(Double price) {
        List<Coffee> coffees = coffeeRepository.findByPrice(price);
        return coffees.stream()
                .map(coffee -> new CoffeeResponse(
                        coffee.getId(),
                        coffee.getName(),
                        coffee.getPrice(),
                        coffee.getDescription()
                ))
                .collect(Collectors.toList());
    }


}