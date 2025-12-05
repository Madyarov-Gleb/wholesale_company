package com.github.MadyarovGleb.wholesale.company.controller;

import com.github.MadyarovGleb.wholesale.company.dto.GoodSalesDTO;
import com.github.MadyarovGleb.wholesale.company.dao.Good;
import com.github.MadyarovGleb.wholesale.company.service.StatisticsService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class StatisticsController {

    private final StatisticsService statisticsService;

    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping("/statistics")
    public String statistics(
            @RequestParam(required = false) Long manualGoodId,
            @RequestParam(required = false) Long selectedGoodId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end,
            Model model) {

        // Список всех товаров для выпадающего списка
        List<Good> goods = statisticsService.getAllGoods();
        model.addAttribute("goods", goods);

        // Топ 5 популярных товаров
        List<GoodSalesDTO> topGoods = statisticsService.getTop5Goods();
        model.addAttribute("topGoods", topGoods);

        // Определяем какой товар выбран
        Long goodId = selectedGoodId != null ? selectedGoodId : manualGoodId;
        model.addAttribute("manualGoodId", manualGoodId);
        model.addAttribute("selectedGoodId", selectedGoodId);
        model.addAttribute("start", start);
        model.addAttribute("end", end);

        if (goodId != null) {
            // Если даты не заданы, берем все возможные
            if (start == null) start = LocalDate.of(2000, 1, 1);
            if (end == null) end = LocalDate.now();

            List<Object[]> sales = statisticsService.getSalesByGoodBetweenDates(goodId, start, end);
            model.addAttribute("salesData", sales);

            // Данные для графика
            List<String> dates = sales.stream()
                    .map(r -> r[0].toString())
                    .toList();

            List<Long> values = sales.stream()
                    .map(r -> ((Number) r[1]).longValue())
                    .toList();

            model.addAttribute("dates", dates);
            model.addAttribute("values", values);
        }

        return "statistics/index";
    }
}
