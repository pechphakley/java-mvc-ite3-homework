package co.istad.phakley.restApi.controller;

import co.istad.phakley.restApi.dto.CoffeeResponse;
import co.istad.phakley.restApi.service.CoffeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/coffees")
public class CoffeeController {

    private final CoffeeService coffeeService;

    public CoffeeController(CoffeeService coffeeService) {
        this.coffeeService = coffeeService;
    }

    @GetMapping
    public List<CoffeeResponse> getAllCoffees() {
        return coffeeService.getCoffee();
    }

    @GetMapping("/{id}")
    public CoffeeResponse getCoffeeById(@PathVariable Integer id) {
        return coffeeService.getCoffeeById(id);
    }

    @GetMapping("/search/price")
    public List<CoffeeResponse> getCoffeeByPrice(@RequestParam Double price) {
        return coffeeService.getCoffeeByPrice(price);
    }


}