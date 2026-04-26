package com.unadgestiondocs.app.controller;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.hibernate.mapping.Any;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.unadgestiondocs.app.entity.Estudiante;
import com.unadgestiondocs.app.models.ReporteInventario;
import com.unadgestiondocs.app.service.EstudianteService;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.io.ByteArrayOutputStream;
import java.time.ZoneId;
import java.util.Date;

@RestController
@RequestMapping("api/estudiante")
@CrossOrigin(origins = "*")
public class EstudianteController {

	@Autowired
	private EstudianteService estudianteService;

	/* listar estudiantes */

	@GetMapping("listar")
	public ResponseEntity<List<Estudiante>> listaEstudiantes() {
		List<Estudiante> list = estudianteService.estudiantes();
		return new ResponseEntity(list, HttpStatus.OK);
	}

	@PostMapping("/registrar")
	public ResponseEntity<Estudiante> create(@RequestBody Estudiante estudiante) {
		return new ResponseEntity<>(estudianteService.save(estudiante), HttpStatus.CREATED);

	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable Long id) {
		Optional<Estudiante> oEstudiante = estudianteService.findById(id);

		if (!oEstudiante.isPresent()) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(oEstudiante);

	}

	@GetMapping("/porperiodo/{periodo}")
	public ResponseEntity<List<Estudiante>> estudiantePorPeriodo(@PathVariable String periodo) {
		List<Estudiante> lista = this.estudianteService.estudianteSPorPeriodo(periodo);
		
		return new ResponseEntity<List<Estudiante>>(lista, HttpStatus.OK);

	}
	
	@GetMapping("/porvigencia/{vigencia}")
	public ResponseEntity<List<Estudiante>> estudiantePorVigencia(@PathVariable String vigencia) {
		List<Estudiante> lista = this.estudianteService.estudianteSPorVigencia(vigencia);
		
		return new ResponseEntity<List<Estudiante>>(lista, HttpStatus.OK);

	}
	
	@GetMapping("/porestado/{estado}")
	public ResponseEntity<List<Estudiante>> estudiantePorEstado(@PathVariable String estado) {
		List<Estudiante> lista = this.estudianteService.estudianteSPorEstado(estado);
		
		return new ResponseEntity<List<Estudiante>>(lista, HttpStatus.OK);

	}
	
	@GetMapping("/inventario/periodo/{periodo}")
	public ResponseEntity<List<Map<String,Object>>> estudianteReporte(@PathVariable String periodo) {
		List<Map<String,Object>> lista = this.estudianteService.estudianteSPorReporte(periodo);
		
		return new ResponseEntity<List<Map<String,Object>>>(lista, HttpStatus.OK);

	}
	@GetMapping("/inventario/anio/{anio}")
	public ResponseEntity<List<Map<String,Object>>> estudianteInventarioAnio(@PathVariable String anio) {
		List<Map<String,Object>> lista = this.estudianteService.estudiantesPorReporteAnio(anio);
		
		return new ResponseEntity<List<Map<String,Object>>>(lista, HttpStatus.OK);

	}
	
	@GetMapping("/inventario/todos/{estado}")
	public ResponseEntity<List<Map<String,Object>>> estudianteInventarioTodos(@PathVariable String estado) {
		List<Map<String,Object>> lista = this.estudianteService.estudiantesReporteTodos(estado);
		
		return new ResponseEntity<>(lista, HttpStatus.OK);

	}
	
	@GetMapping("/inventario/excel/todos/{estado}")
	public ResponseEntity<byte[]> generarInventarioExcelTodo(@PathVariable String estado) throws IOException {
	    List<Map<String, Object>> estudiantes = estudianteService.estudiantesReporteTodos(estado);

	    ClassPathResource plantilla = new ClassPathResource("plantillas/inventario.xlsx");
	    Workbook workbook = new XSSFWorkbook(plantilla.getInputStream());
	    Sheet hoja = workbook.getSheetAt(0);

	    // Crear estilo con bordes negros
	    CellStyle estiloConBordes = workbook.createCellStyle();
	    estiloConBordes.setBorderTop(BorderStyle.THIN);
	    estiloConBordes.setBorderBottom(BorderStyle.THIN);
	    estiloConBordes.setBorderLeft(BorderStyle.THIN);
	    estiloConBordes.setBorderRight(BorderStyle.THIN);
	    estiloConBordes.setTopBorderColor(IndexedColors.BLACK.getIndex());
	    estiloConBordes.setBottomBorderColor(IndexedColors.BLACK.getIndex());
	    estiloConBordes.setLeftBorderColor(IndexedColors.BLACK.getIndex());
	    estiloConBordes.setRightBorderColor(IndexedColors.BLACK.getIndex());

	    int filaInicio = 19;

	    for (int i = 0; i < estudiantes.size(); i++) {
	        if (i > 11) {
	            // Insertar una fila nueva con estilos anteriores
	            hoja.shiftRows(filaInicio + i, hoja.getLastRowNum(), 1); // mueve hacia abajo
	            Row filaOrigen = hoja.getRow(filaInicio + i - 1);
	            Row nuevaFila = hoja.createRow(filaInicio + i);

	            if (filaOrigen != null) {
	                for (int c = filaOrigen.getFirstCellNum(); c < filaOrigen.getLastCellNum(); c++) {
	                    Cell celdaOrigen = filaOrigen.getCell(c);
	                    if (celdaOrigen != null) {
	                        Cell nuevaCelda = nuevaFila.createCell(c);
	                        nuevaCelda.setCellStyle(celdaOrigen.getCellStyle());
	                        switch (celdaOrigen.getCellType()) {
	                            case STRING -> nuevaCelda.setCellValue(celdaOrigen.getStringCellValue());
	                            case NUMERIC -> nuevaCelda.setCellValue(celdaOrigen.getNumericCellValue());
	                            case BOOLEAN -> nuevaCelda.setCellValue(celdaOrigen.getBooleanCellValue());
	                            case FORMULA -> nuevaCelda.setCellFormula(celdaOrigen.getCellFormula());
	                            default -> {}
	                        }
	                    }
	                }
	            }

	            // Reaplicar combinaciones si es necesario
	            List<CellRangeAddress> combinaciones = hoja.getMergedRegions();
	            for (CellRangeAddress region : combinaciones) {
	                if (region.getFirstRow() == filaInicio + i - 1) {
	                    CellRangeAddress nuevaRegion = new CellRangeAddress(
	                        region.getFirstRow() + 1,
	                        region.getLastRow() + 1,
	                        region.getFirstColumn(),
	                        region.getLastColumn()
	                    );
	                    hoja.addMergedRegion(nuevaRegion);
	                }
	            }
	        }

	        Map<String, Object> est = estudiantes.get(i);

	        Row fila = hoja.getRow(filaInicio + i);
	        if (fila == null) fila = hoja.createRow(filaInicio + i);

	        String consecutivoCarpeta = est.get("consecutivocarpeta") != null ? est.get("consecutivocarpeta").toString() : "";
	        String consecutivoCaja = est.get("consecutivocaja") != null ? est.get("consecutivocaja").toString() : "";
	        String identificacion = est.get("identificacion") != null ? est.get("identificacion").toString() : "";
	        String nombres = est.get("nombres") != null ? est.get("nombres").toString() : "";
	        String primapellido = est.get("primapellido") != null ? est.get("primapellido").toString() : "";
	        String segapellido = est.get("segapellido") != null ? est.get("segapellido").toString() : "";
	        String nomprograma = est.get("nomprograma") != null ? est.get("nomprograma").toString() : "";
	        String numfolios = est.get("numfolios") != null ? est.get("numfolios").toString() : "";
	        String serieosubserie = est.get("serieosubserie") != null ? est.get("serieosubserie").toString() : "";
	        String codseriedoc = est.get("codseriedoc") != null ? est.get("codseriedoc").toString() : "";

	        String nombreCompleto = identificacion + " " + nombres + " " + primapellido + " " + segapellido + " " + nomprograma;

	        crearCeldaConEstilo(fila, 1, consecutivoCarpeta, estiloConBordes);
	        crearCeldaConEstilo(fila, 3, consecutivoCaja, estiloConBordes);
	        crearCeldaConEstilo(fila, 4, codseriedoc, estiloConBordes);
	        crearCeldaConEstilo(fila, 6, nombreCompleto, estiloConBordes);
	        crearCeldaConEstilo(fila, 8, serieosubserie, estiloConBordes);

	        LocalDate fechaDesde = toLocalDate(est.get("fechadesde"));
	        LocalDate fechaHasta = toLocalDate(est.get("fechahasta"));

	        if (fechaDesde != null) {
	            crearCeldaConEstilo(fila, 10, fechaDesde.getDayOfMonth(), estiloConBordes);
	            crearCeldaConEstilo(fila, 11, fechaDesde.getMonthValue(), estiloConBordes);
	            crearCeldaConEstilo(fila, 12, fechaDesde.getYear(), estiloConBordes);
	        }

	        if (fechaHasta != null) {
	            crearCeldaConEstilo(fila, 13, fechaHasta.getDayOfMonth(), estiloConBordes);
	            crearCeldaConEstilo(fila, 14, fechaHasta.getMonthValue(), estiloConBordes);
	            crearCeldaConEstilo(fila, 15, fechaHasta.getYear(), estiloConBordes);
	        }

	        crearCeldaConEstilo(fila, 16, numfolios, estiloConBordes);
	    }

	    ByteArrayOutputStream out = new ByteArrayOutputStream();
	    workbook.write(out);
	    workbook.close();

	    HttpHeaders headers = new HttpHeaders();
	    headers.setContentDisposition(ContentDisposition.builder("attachment")
	        .filename("inventario_" + estado + ".xlsx")
	        .build());
	    headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));

	    return new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
	}
	
	@GetMapping("/inventario/excel/periodo/{periodo}")
	public ResponseEntity<byte[]> generarInventarioExcelPeriodo(@PathVariable String periodo) throws IOException {
	    List<Map<String, Object>> estudiantes = estudianteService.estudianteSPorReporte(periodo);

	    ClassPathResource plantilla = new ClassPathResource("plantillas/inventario.xlsx");
	    Workbook workbook = new XSSFWorkbook(plantilla.getInputStream());
	    Sheet hoja = workbook.getSheetAt(0);

	    // Crear estilo con bordes negros
	    CellStyle estiloConBordes = workbook.createCellStyle();
	    estiloConBordes.setBorderTop(BorderStyle.THIN);
	    estiloConBordes.setBorderBottom(BorderStyle.THIN);
	    estiloConBordes.setBorderLeft(BorderStyle.THIN);
	    estiloConBordes.setBorderRight(BorderStyle.THIN);
	    estiloConBordes.setTopBorderColor(IndexedColors.BLACK.getIndex());
	    estiloConBordes.setBottomBorderColor(IndexedColors.BLACK.getIndex());
	    estiloConBordes.setLeftBorderColor(IndexedColors.BLACK.getIndex());
	    estiloConBordes.setRightBorderColor(IndexedColors.BLACK.getIndex());

	    int filaInicio = 19;

	    for (int i = 0; i < estudiantes.size(); i++) {
	        if (i > 11) {
	            // Insertar una fila nueva con estilos anteriores
	            hoja.shiftRows(filaInicio + i, hoja.getLastRowNum(), 1); // mueve hacia abajo
	            Row filaOrigen = hoja.getRow(filaInicio + i - 1);
	            Row nuevaFila = hoja.createRow(filaInicio + i);

	            if (filaOrigen != null) {
	                for (int c = filaOrigen.getFirstCellNum(); c < filaOrigen.getLastCellNum(); c++) {
	                    Cell celdaOrigen = filaOrigen.getCell(c);
	                    if (celdaOrigen != null) {
	                        Cell nuevaCelda = nuevaFila.createCell(c);
	                        nuevaCelda.setCellStyle(celdaOrigen.getCellStyle());
	                        switch (celdaOrigen.getCellType()) {
	                            case STRING -> nuevaCelda.setCellValue(celdaOrigen.getStringCellValue());
	                            case NUMERIC -> nuevaCelda.setCellValue(celdaOrigen.getNumericCellValue());
	                            case BOOLEAN -> nuevaCelda.setCellValue(celdaOrigen.getBooleanCellValue());
	                            case FORMULA -> nuevaCelda.setCellFormula(celdaOrigen.getCellFormula());
	                            default -> {}
	                        }
	                    }
	                }
	            }

	            // Reaplicar combinaciones si es necesario
	            List<CellRangeAddress> combinaciones = hoja.getMergedRegions();
	            for (CellRangeAddress region : combinaciones) {
	                if (region.getFirstRow() == filaInicio + i - 1) {
	                    CellRangeAddress nuevaRegion = new CellRangeAddress(
	                        region.getFirstRow() + 1,
	                        region.getLastRow() + 1,
	                        region.getFirstColumn(),
	                        region.getLastColumn()
	                    );
	                    hoja.addMergedRegion(nuevaRegion);
	                }
	            }
	        }

	        Map<String, Object> est = estudiantes.get(i);

	        Row fila = hoja.getRow(filaInicio + i);
	        if (fila == null) fila = hoja.createRow(filaInicio + i);

	        String consecutivoCarpeta = est.get("consecutivocarpeta") != null ? est.get("consecutivocarpeta").toString() : "";
	        String consecutivoCaja = est.get("consecutivocaja") != null ? est.get("consecutivocaja").toString() : "";
	        String identificacion = est.get("identificacion") != null ? est.get("identificacion").toString() : "";
	        String nombres = est.get("nombres") != null ? est.get("nombres").toString() : "";
	        String primapellido = est.get("primapellido") != null ? est.get("primapellido").toString() : "";
	        String segapellido = est.get("segapellido") != null ? est.get("segapellido").toString() : "";
	        String nomprograma = est.get("nomprograma") != null ? est.get("nomprograma").toString() : "";
	        String numfolios = est.get("numfolios") != null ? est.get("numfolios").toString() : "";
	        String serieosubserie = est.get("serieosubserie") != null ? est.get("serieosubserie").toString() : "";
	        String codseriedoc = est.get("codseriedoc") != null ? est.get("codseriedoc").toString() : "";

	        String nombreCompleto = identificacion + " " + nombres + " " + primapellido + " " + segapellido + " " + nomprograma;

	        crearCeldaConEstilo(fila, 1, consecutivoCarpeta, estiloConBordes);
	        crearCeldaConEstilo(fila, 3, consecutivoCaja, estiloConBordes);
	        crearCeldaConEstilo(fila, 4, codseriedoc, estiloConBordes);
	        crearCeldaConEstilo(fila, 6, nombreCompleto, estiloConBordes);
	        crearCeldaConEstilo(fila, 8, serieosubserie, estiloConBordes);

	        LocalDate fechaDesde = toLocalDate(est.get("fechadesde"));
	        LocalDate fechaHasta = toLocalDate(est.get("fechahasta"));

	        if (fechaDesde != null) {
	            crearCeldaConEstilo(fila, 10, fechaDesde.getDayOfMonth(), estiloConBordes);
	            crearCeldaConEstilo(fila, 11, fechaDesde.getMonthValue(), estiloConBordes);
	            crearCeldaConEstilo(fila, 12, fechaDesde.getYear(), estiloConBordes);
	        }

	        if (fechaHasta != null) {
	            crearCeldaConEstilo(fila, 13, fechaHasta.getDayOfMonth(), estiloConBordes);
	            crearCeldaConEstilo(fila, 14, fechaHasta.getMonthValue(), estiloConBordes);
	            crearCeldaConEstilo(fila, 15, fechaHasta.getYear(), estiloConBordes);
	        }

	        crearCeldaConEstilo(fila, 16, numfolios, estiloConBordes);
	    }

	    ByteArrayOutputStream out = new ByteArrayOutputStream();
	    workbook.write(out);
	    workbook.close();

	    HttpHeaders headers = new HttpHeaders();
	    headers.setContentDisposition(ContentDisposition.builder("attachment")
	        .filename("inventario_" + periodo + ".xlsx")
	        .build());
	    headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));

	    return new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
	}

	
	
	@GetMapping("/inventario/excel/anio/{anio}")
	public ResponseEntity<byte[]> generarInventarioExcel(@PathVariable String anio) throws IOException {
	    List<Map<String, Object>> estudiantes = estudianteService.estudiantesPorReporteAnio(anio);

	    ClassPathResource plantilla = new ClassPathResource("plantillas/inventario.xlsx");
	    Workbook workbook = new XSSFWorkbook(plantilla.getInputStream());
	    Sheet hoja = workbook.getSheetAt(0);

	    // Crear estilo con bordes negros
	    CellStyle estiloConBordes = workbook.createCellStyle();
	    estiloConBordes.setBorderTop(BorderStyle.THIN);
	    estiloConBordes.setBorderBottom(BorderStyle.THIN);
	    estiloConBordes.setBorderLeft(BorderStyle.THIN);
	    estiloConBordes.setBorderRight(BorderStyle.THIN);
	    estiloConBordes.setTopBorderColor(IndexedColors.BLACK.getIndex());
	    estiloConBordes.setBottomBorderColor(IndexedColors.BLACK.getIndex());
	    estiloConBordes.setLeftBorderColor(IndexedColors.BLACK.getIndex());
	    estiloConBordes.setRightBorderColor(IndexedColors.BLACK.getIndex());

	    int filaInicio = 19;

	    for (int i = 0; i < estudiantes.size(); i++) {
	        if (i == 12) {
	            // Insertar una fila nueva con estilos anteriores
	            hoja.shiftRows(filaInicio + i, hoja.getLastRowNum(), 1); // mueve hacia abajo
	            Row filaOrigen = hoja.getRow(filaInicio + i - 1);
	            Row nuevaFila = hoja.createRow(filaInicio + i);

	            if (filaOrigen != null) {
	                for (int c = filaOrigen.getFirstCellNum(); c < filaOrigen.getLastCellNum(); c++) {
	                    Cell celdaOrigen = filaOrigen.getCell(c);
	                    if (celdaOrigen != null) {
	                        Cell nuevaCelda = nuevaFila.createCell(c);
	                        nuevaCelda.setCellStyle(celdaOrigen.getCellStyle());
	                        switch (celdaOrigen.getCellType()) {
	                            case STRING -> nuevaCelda.setCellValue(celdaOrigen.getStringCellValue());
	                            case NUMERIC -> nuevaCelda.setCellValue(celdaOrigen.getNumericCellValue());
	                            case BOOLEAN -> nuevaCelda.setCellValue(celdaOrigen.getBooleanCellValue());
	                            case FORMULA -> nuevaCelda.setCellFormula(celdaOrigen.getCellFormula());
	                            default -> {}
	                        }
	                    }
	                }
	            }

	            // Reaplicar combinaciones si es necesario
	            List<CellRangeAddress> combinaciones = hoja.getMergedRegions();
	            for (CellRangeAddress region : combinaciones) {
	                if (region.getFirstRow() == filaInicio + i - 1) {
	                    CellRangeAddress nuevaRegion = new CellRangeAddress(
	                        region.getFirstRow() + 1,
	                        region.getLastRow() + 1,
	                        region.getFirstColumn(),
	                        region.getLastColumn()
	                    );
	                    hoja.addMergedRegion(nuevaRegion);
	                }
	            }
	        }

	        Map<String, Object> est = estudiantes.get(i);

	        Row fila = hoja.getRow(filaInicio + i);
	        if (fila == null) fila = hoja.createRow(filaInicio + i);

	        String consecutivoCarpeta = est.get("consecutivocarpeta") != null ? est.get("consecutivocarpeta").toString() : "";
	        String consecutivoCaja = est.get("consecutivocaja") != null ? est.get("consecutivocaja").toString() : "";
	        String identificacion = est.get("identificacion") != null ? est.get("identificacion").toString() : "";
	        String nombres = est.get("nombres") != null ? est.get("nombres").toString() : "";
	        String primapellido = est.get("primapellido") != null ? est.get("primapellido").toString() : "";
	        String segapellido = est.get("segapellido") != null ? est.get("segapellido").toString() : "";
	        String nomprograma = est.get("nomprograma") != null ? est.get("nomprograma").toString() : "";
	        String numfolios = est.get("numfolios") != null ? est.get("numfolios").toString() : "";
	        String serieosubserie = est.get("serieosubserie") != null ? est.get("serieosubserie").toString() : "";
	        String codseriedoc = est.get("codseriedoc") != null ? est.get("codseriedoc").toString() : "";

	        String nombreCompleto = identificacion + " " + nombres + " " + primapellido + " " + segapellido + " " + nomprograma;

	        crearCeldaConEstilo(fila, 1, consecutivoCarpeta, estiloConBordes);
	        crearCeldaConEstilo(fila, 3, consecutivoCaja, estiloConBordes);
	        crearCeldaConEstilo(fila, 4, codseriedoc, estiloConBordes);
	        crearCeldaConEstilo(fila, 6, nombreCompleto, estiloConBordes);
	        crearCeldaConEstilo(fila, 8, serieosubserie, estiloConBordes);

	        LocalDate fechaDesde = toLocalDate(est.get("fechadesde"));
	        LocalDate fechaHasta = toLocalDate(est.get("fechahasta"));

	        if (fechaDesde != null) {
	            crearCeldaConEstilo(fila, 10, fechaDesde.getDayOfMonth(), estiloConBordes);
	            crearCeldaConEstilo(fila, 11, fechaDesde.getMonthValue(), estiloConBordes);
	            crearCeldaConEstilo(fila, 12, fechaDesde.getYear(), estiloConBordes);
	        }

	        if (fechaHasta != null) {
	            crearCeldaConEstilo(fila, 13, fechaHasta.getDayOfMonth(), estiloConBordes);
	            crearCeldaConEstilo(fila, 14, fechaHasta.getMonthValue(), estiloConBordes);
	            crearCeldaConEstilo(fila, 15, fechaHasta.getYear(), estiloConBordes);
	        }

	        crearCeldaConEstilo(fila, 16, numfolios, estiloConBordes);
	    }

	    ByteArrayOutputStream out = new ByteArrayOutputStream();
	    workbook.write(out);
	    workbook.close();

	    HttpHeaders headers = new HttpHeaders();
	    headers.setContentDisposition(ContentDisposition.builder("attachment")
	        .filename("inventario_" + anio + ".xlsx")
	        .build());
	    headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));

	    return new ResponseEntity<>(out.toByteArray(), headers, HttpStatus.OK);
	}

	// Método auxiliar para crear celda con bordes
	private void crearCeldaConEstilo(Row fila, int index, String valor, CellStyle estilo) {
	    Cell celda = fila.createCell(index);
	    celda.setCellValue(valor);
	    celda.setCellStyle(estilo);
	}

	private void crearCeldaConEstilo(Row fila, int index, int valor, CellStyle estilo) {
	    Cell celda = fila.createCell(index);
	    celda.setCellValue(valor);
	    celda.setCellStyle(estilo);
	}


	private LocalDate toLocalDate(Object fecha) {
	    if (fecha instanceof java.sql.Date) {
	        return ((java.sql.Date) fecha).toLocalDate();
	    } else if (fecha instanceof java.util.Date) {
	        return ((java.util.Date) fecha).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
	    }
	    return null;
	}

}
