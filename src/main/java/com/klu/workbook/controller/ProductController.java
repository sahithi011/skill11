package com.klu.workbook.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.workbook.model.Product;
import com.klu.workbook.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable int id)
    {
        return service.getProductById(id);
    }
}