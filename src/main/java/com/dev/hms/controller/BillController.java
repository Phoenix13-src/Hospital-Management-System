package com.dev.hms.controller;


import com.dev.hms.models.Bill;
import com.dev.hms.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Bill")
public class BillController {

    @Autowired
    BillService billService;

    @GetMapping("/getAllBills")
    public List<Bill> getAllBills() {
        System.out.println("Fetching all bills");
        return billService.getAllBills();
    }

    @PostMapping("/createBill")
    public Bill createBill(@RequestBody Bill bill) {
        System.out.println("Creating a new bill");
        return billService.createBill(bill);
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id) {
        System.out.println("Fetching a bill by id " + id);
        return billService.getBillById(id);
    }

    @PutMapping("/{id}")
    public Bill updateBill(@PathVariable Long id) {
        System.out.println("Updating bill by id " + id);
        return billService.updateBill(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable Long id) {
        System.out.println("Bill info is deleted for id " + id);
        billService.deleteBill(id);
    }
}
