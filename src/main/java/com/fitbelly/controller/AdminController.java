package com.fitbelly.controller;

import com.fitbelly.model.Encuesta;
import com.fitbelly.repository.EncuestaRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private EncuestaRepository encuestaRepository;

    // 1. Muestra la pantalla de login
    @GetMapping
    public String mostrarLoginAdmin() {
        return "admin-login";
    }

    // 2. Valida la clave y descarga el Excel
    @PostMapping("/descargar")
    public void descargarExcel(@RequestParam("password") String password, HttpServletResponse response) throws IOException {
        
        // SEGURIDAD BÁSICA 
        if (!password.equals("fitbelly2026")) {
            response.sendRedirect("/admin?error=true");
            return;
        }

        List<Encuesta> encuestas = encuestaRepository.findAll();

        // Configurar la respuesta HTTP para descargar un archivo
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=Encuestas_FITbelly.xlsx");

        // Crear el archivo Excel en memoria
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Resultados");

        // Crear la fila de cabeceras
        Row headerRow = sheet.createRow(0);
        String[] columnas = {"ID", "Calidad", "Servicio", "Ambiente", "Comentarios", "Fecha"};
        for (int i = 0; i < columnas.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columnas[i]);
        }

        // Llenar los datos
        int rowNum = 1;
        for (Encuesta e : encuestas) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(e.getId());
            row.createCell(1).setCellValue(e.getPuntuacionCalidad());
            row.createCell(2).setCellValue(e.getPuntuacionServicio());
            row.createCell(3).setCellValue(e.getPuntuacionAmbiente());
            row.createCell(4).setCellValue(e.getComentarios() != null ? e.getComentarios() : "");
            row.createCell(5).setCellValue(e.getFechaCreacion() != null ? e.getFechaCreacion().toString() : "");
        }

        // Autoajustar columnas
        for (int i = 0; i < columnas.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Escribir el archivo en la respuesta y cerrarlo
        workbook.write(response.getOutputStream());
        workbook.close();
    }
}
