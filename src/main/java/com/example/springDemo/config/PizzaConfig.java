package com.example.springDemo.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Data
public class PizzaConfig {
    private String crust;
    private String sauce;
    private String toppings;

}
