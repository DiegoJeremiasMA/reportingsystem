package com.example;

import java.util.Arrays;
import java.util.List;

public class Application {

    public void generateUserReport(ReportFactory factory, List<String> reportData) {
        Report report = factory.createReport();

        report.generate(reportData);
    }

    public List<String> getDataFromMariaDB() {
        System.out.println("Consultando datos de ventas desde MariaDB...");
        return Arrays.asList("Venta_ID: 1, Producto: Laptop, Cantidad: 2, Total: 15000",
                "Venta_ID: 2, Producto: Mouse, Cantidad: 5, Total: 1250");
    }

    public static void main(String[] args) {
        Application app = new Application();

        List<String> salesData = app.getDataFromMariaDB();

        System.out.println("\n--- Solicitud para generar un reporte PDF ---");
        ReportFactory pdfFactory = new PdfReportFactory();
        app.generateUserReport(pdfFactory, salesData);

        System.out.println("\n--- Solicitud para generar un reporte Excel ---");
        ReportFactory excelFactory = new ExcelReportFactory();
        app.generateUserReport(excelFactory, salesData);
    }
}
