package com.pluralsight.sneakerdrop.service;

import com.pluralsight.sneakerdrop.models.Sneaker;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Service
public class SneakerService {

    private final List<Sneaker> sneakers = new ArrayList<>();

    public SneakerService(){

        sneakers.add(new Sneaker(12,"Nike","Home Depot 7s", new BigDecimal("19.99")));
        sneakers.add(new Sneaker(58, "Adidas", "Deacon Howard Chapter 8 Verse 11", new BigDecimal("29.99")));
        sneakers.add(new Sneaker(45, "Jordan", "Banana Pudding Stomper 45", new BigDecimal("24.99")));
        sneakers.add(new Sneaker(32, "Air Forces", "Sonic Boom Utility Boots", new BigDecimal("44.99")));
        sneakers.add(new Sneaker(29, "New Balance", "Moon Jumper Janet Jackson Supreme", new BigDecimal("49.99")));
    }

    public List<Sneaker> getAll() {
        return sneakers;
    }
}
