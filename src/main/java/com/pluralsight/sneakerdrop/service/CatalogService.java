package com.pluralsight.sneakerdrop.service;

import com.pluralsight.sneakerdrop.models.Catalog;
import org.springframework.stereotype.Service;

@Service
public class CatalogService {

    private final SneakerService sneakerService;
    private final BrandService brandService;

    public CatalogService(SneakerService sneakerService, BrandService brandService) {
        this.sneakerService = sneakerService;
        this.brandService = brandService;
    }

    public Catalog getCatalog() {
        return new Catalog(sneakerService.getAll(), brandService.getAll());
    }
}
