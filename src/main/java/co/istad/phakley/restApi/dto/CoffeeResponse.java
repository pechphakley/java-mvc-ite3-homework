package co.istad.phakley.restApi.dto;

import java.math.BigDecimal;

public record CoffeeResponse(
        Integer id,
        String name,
        Double price,
        String description
) {


}
