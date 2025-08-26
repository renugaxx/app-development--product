package com.examly.springapp.controller;

import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.SupplierRepo;
import com.examly.springapp.repository.InventoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;

@RestController
@RequestMapping("/export")
@RequiredArgsConstructor
public class ExportController {

    private final ProductRepo productRepo;
    private final SupplierRepo supplierRepo;
    private final InventoryRepo inventoryRepo;

    @GetMapping("/products.csv")
    public void productsCsv(HttpServletResponse res) throws Exception {
        res.setContentType("text/csv");
        res.setHeader("Content-Disposition", "attachment; filename=products.csv");

        try (PrintWriter w = res.getWriter()) {
            w.println("id,name,price,category,supplier");
            productRepo.findAll().forEach(p -> {
                String c = (p.getCategory() != null) ? p.getCategory().getName() : "";
                String s = (p.getSupplier() != null) ? p.getSupplier().getName() : "";
                w.println(p.getProductId() + "," +
                          p.getProductName() + "," +
                          p.getPrice() + "," +
                          c + "," +
                          s);
            });
            w.flush();
        }
    }
}
