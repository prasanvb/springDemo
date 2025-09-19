package com.example.springDemo;

import com.example.springDemo.config.PizzaConfig;
import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Log
public class SpringDemoApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(SpringDemoApplication.class, args);


    }

    @Override
    public void run(String... args) throws Exception {
        final PizzaConfig pizza = new PizzaConfig("hand tossed", "tomoato", "mushroom and pizza");

        log.info(
                String.format("I want %s pizza with %s sauce, toppings %s to go.",
                        pizza.getCrust(),
                        pizza.getSauce(),
                        pizza.getToppings()
                ));
        log.info("I want " + pizza.getCrust() + " cheese pizza to go.");


    }
}
