package com.pluralsight.sneakerdrop.service;

import com.pluralsight.sneakerdrop.models.Brand;
import com.pluralsight.sneakerdrop.models.Headquarters;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BrandService {

    private final List<Brand> brands = new ArrayList<>();

    public BrandService(){
        brands.add(new Brand(9, "Nike", new Headquarters("Liberty City", "USA")));
        brands.add(new Brand(5, "Jordan", new Headquarters("Shadow Keep", "The Shadow Keep")));
        brands.add(new Brand(1, "Adidas", new Headquarters("Atlanta", "USA")));
        brands.add(new Brand(2, "New Balance", new Headquarters("City of Tears", "Hallownest")));
        brands.add(new Brand(7, "Air Forces", new Headquarters("Pharloom Bay", "Pharloom")));

    }

    public List<Brand> getAll(){
        return brands;
    }

}
