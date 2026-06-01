package co.istad.phakley.restApi.service;

import co.istad.phakley.restApi.dto.CoffeeResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CoffeeService {
   List<CoffeeResponse> getCoffee();

   // Search coffee by ID
   CoffeeResponse getCoffeeById(Integer id);

   // Search coffees by exact price
   List<CoffeeResponse> getCoffeeByPrice(Double price);

   // Optional: Search coffees by price range
}