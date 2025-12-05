package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Bill;
import com.example.demo.model.BillItemm;
import com.example.demo.repo.billrepository;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/api/bill")

public class billcontroller{
@Autowired
private billrepository billrep;
@PostMapping("/create")

public Bill createbill(@RequestBody Bill bill) {
	


    if (bill.getItems() == null || bill.getItems().isEmpty()) {
        throw new RuntimeException("No items found in bill");
    }

    double total = 0;

    for (BillItemm itemm : bill.getItems()) {
        double amount = itemm.getPrice() * itemm.getQuantity();
        itemm.setAmount(amount);
        itemm.setBill(bill);
        total += amount;
    }

    bill.setTotal(total);
    return billrep.save(bill);   
}
}