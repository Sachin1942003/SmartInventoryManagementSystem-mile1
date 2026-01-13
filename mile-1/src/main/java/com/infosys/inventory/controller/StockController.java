package com.infosys.inventory.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StockController {

    @GetMapping("/stocks")
    public String viewStocks() {
        return "Stock list fetched successfully";
    }
}