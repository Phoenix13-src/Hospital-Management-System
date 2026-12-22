package com.dev.hms.service;

import com.dev.hms.models.Bill;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
public class BillService {

    public List<Bill> getAllBills() {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Bill createBill(@RequestBody Bill bill) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Bill getBillById(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }

    public Bill updateBill(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
        return null;
    }
    public void deleteBill(@PathVariable Long id) {
        try {
            System.out.println("Into the service layer");
        } catch (Exception e) {
            System.out.println("Error message: " + e.getMessage());
        }
    }
}
