package co.istad.phakley.restApi.repository;

import co.istad.phakley.restApi.domain.Coffee;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class CoffeeRepository {

    private List<Coffee> coffees;

    @Bean
    public List<Coffee> beanCoffee(){
        Coffee coffee = new Coffee(1, "espresso", 200.00, "drink");
        Coffee coffee1 = new Coffee(2, "americano", 5000.0, "drink");
        Coffee coffee2 = new Coffee(3, "caffèlatte", 5000.00, "drink");
        coffees = Arrays.asList(coffee, coffee1, coffee2);
        return coffees;
    }

    // Method to find coffee by ID
    public Coffee findById(Integer id) {
        return coffees.stream()
                .filter(coffee -> coffee.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Coffee> findByPrice(Double price) {
        return coffees.stream()
                .filter(coffee -> coffee.getPrice().equals(price))
                .collect(Collectors.toList());
    }


}