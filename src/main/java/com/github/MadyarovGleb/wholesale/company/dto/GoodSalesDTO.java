package com.github.MadyarovGleb.wholesale.company.dto;

public class GoodSalesDTO {
    private Long id;
    private String name;
    private Long salesSum;

    public GoodSalesDTO(Long id, String name, Long salesSum) {
        this.id = id;
        this.name = name;
        this.salesSum = salesSum;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Long getSalesSum() {
        return salesSum;
    }
}
