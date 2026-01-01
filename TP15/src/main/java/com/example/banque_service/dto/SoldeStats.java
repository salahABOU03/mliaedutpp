package com.example.banque_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SoldeStats {
    private Integer count;
    private Double sum;
    private Double average;
}
