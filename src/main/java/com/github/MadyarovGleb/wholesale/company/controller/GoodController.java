package com.github.MadyarovGleb.wholesale.company.controller;

import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.service.GoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/goods")
@RequiredArgsConstructor
public class GoodController {

    private final GoodService goodService;

    @GetMapping
    public String listGoods(Model model) {
        model.addAttribute("goodsList", goodService.findAll());
        return "goods/list";
    }

    @GetMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createForm(Model model) {
        model.addAttribute("good", new Good());
        return "goods/form";
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String create(@ModelAttribute Good good) {
        goodService.create(good);
        return "redirect:/goods";
    }

    @GetMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String editForm(@PathVariable Long id, Model model) {
        Good good = goodService.findById(id).orElseThrow(() -> new RuntimeException("Good not found"));
        model.addAttribute("good", good);
        return "goods/form";
    }

    @PostMapping("/edit/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String edit(@PathVariable Long id, @ModelAttribute Good good) {
        good.setId(id);
        goodService.update(good);
        return "redirect:/goods";
    }

    @GetMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String delete(@PathVariable Long id) {
        goodService.delete(id);
        return "redirect:/goods";
    }

    @PostMapping("/priority/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String setPriority(@PathVariable Long id, @RequestParam Double priority) {
        goodService.setPriority(id, priority);
        return "redirect:/goods";
    }
}
