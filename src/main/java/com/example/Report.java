package com.example;

import java.util.List;

// Interfaz para el "Producto"
// Define las operaciones que todos los reportes deben poder realizar.
public interface Report {
    // Recibe los datos de la base de datos para generar el archivo.
    void generate(List<String> data);
}
