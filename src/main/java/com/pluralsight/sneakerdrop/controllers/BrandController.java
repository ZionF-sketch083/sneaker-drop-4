package com.pluralsight.sneakerdrop.controllers;

import com.pluralsight.sneakerdrop.models.Brand;
import com.pluralsight.sneakerdrop.service.BrandService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/brands")
public class BrandController {

    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    public List<Brand> getAll(){
        return brandService.getAll();
    }
}
