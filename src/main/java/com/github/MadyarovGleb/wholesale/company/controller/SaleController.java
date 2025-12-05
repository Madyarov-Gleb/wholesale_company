package com.github.MadyarovGleb.wholesale.company.controller;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.dao.Sale;
import com.github.MadyarovGleb.wholesale.company.service.GoodService;
import com.github.MadyarovGleb.wholesale.company.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/sales")
@RequiredArgsConstructor
public class SaleController {

    private final SaleService saleService;
    private final GoodService goodService;

    @GetMapping
    public String listSales(Model model) {
        List<Sale> sales = saleService.findAll();
        model.addAttribute("salesList", sales);
        return "sales/list";
    }

    @GetMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createForm(Model model) {
        model.addAttribute("sale", new Sale());
        model.addAttribute("goodsList", goodService.findAll());
        return "sales/form";
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String create(@RequestParam Long goodId, @RequestParam int quantity) {
        Good good = goodService.findById(goodId)
                .orElseThrow(() -> new RuntimeException("Good not found"));
        saleService.createSale(good, quantity);
        return "redirect:/sales";
    }
}
