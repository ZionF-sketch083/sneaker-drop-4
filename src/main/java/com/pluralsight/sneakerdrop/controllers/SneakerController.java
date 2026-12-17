package com.pluralsight.sneakerdrop.controllers;

import com.pluralsight.sneakerdrop.models.Sneaker;
import com.pluralsight.sneakerdrop.service.SneakerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/sneakers")
public class SneakerController {

    private final SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> getAll(){
        return sneakerService.getAll();
    }

}
