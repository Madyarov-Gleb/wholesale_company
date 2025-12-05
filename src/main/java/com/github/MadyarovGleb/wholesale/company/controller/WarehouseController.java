package com.github.MadyarovGleb.wholesale.company.controller;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.service.GoodService;
import com.github.MadyarovGleb.wholesale.company.service.WarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;
    private final GoodService goodService;

    @GetMapping("/warehouse")
    public String viewWarehouses(Model model) {
        List<Good> goodsList = goodService.findAll();
        model.addAttribute("goodsList", goodsList);
        model.addAttribute("warehouseService", warehouseService);
        return "warehouse/list";
    }

    @GetMapping("/warehouse/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addStockForm(Model model) {
        model.addAttribute("goodsList", goodService.findAll());
        return "warehouse/add";
    }

    @PostMapping("/warehouse/add")
    @PreAuthorize("hasRole('ADMIN')")
    public String addStock(@RequestParam Long goodId,
                           @RequestParam int warehouse1Count,
                           @RequestParam int warehouse2Count) {
        warehouseService.addToWarehouse(goodId, warehouse1Count, warehouse2Count);
        return "redirect:/warehouse";
    }
}
