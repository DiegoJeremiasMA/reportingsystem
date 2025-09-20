package com.example;

import java.util.List;

public class PdfReport implements com.example.Report {
    @Override
    public void generate(List<String> data) {
        System.out.println("Generando reporte en formato PDF...");
        data.forEach(System.out::println);
        System.out.println("✅ Reporte PDF generado exitosamente.");
    }
}
