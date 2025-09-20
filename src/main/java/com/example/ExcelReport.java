package com.example;

import java.util.List;

public class ExcelReport implements Report {
    @Override
    public void generate(List<String> data) {
        System.out.println("Generando reporte en formato Excel...");
        data.forEach(row -> System.out.println("Fila: " + row));
        System.out.println("✅ Reporte Excel generado exitosamente.");
    }
}
