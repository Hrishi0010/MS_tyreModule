package Genric_utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class MS_Excel_Utility implements Mistcloud_constraints {

	Workbook workbook;
	DataFormatter formatter = new DataFormatter();

	/**
	 * Load Excel file
	 * 
	 * @return
	 */
	public MS_Excel_Utility(String excelPath) throws IOException {
		FileInputStream fis = new FileInputStream(excel_path);
		workbook = new XSSFWorkbook(fis);
	}

	/**
	 * Read single cell data
	 */
	public String getCellData(String sheetName, int rowNum, int cellNum) {
		Sheet sheet = workbook.getSheet(sheetName);
		Row row = sheet.getRow(rowNum);
		Cell cell = row.getCell(cellNum);
		return formatter.formatCellValue(cell);
	}

	/**
	 * Get last row number
	 */
	public int getLastRowNum(String sheetName) {
		return workbook.getSheet(sheetName).getLastRowNum();
	}

	/**
	 * Read data using headers (BEST PRACTICE)
	 */
	public Map<String, String> getRowDataByHeader(String sheetName, int rowNum) {

		Sheet sheet = workbook.getSheet(sheetName);
		Row headerRow = sheet.getRow(0);
		Row dataRow = sheet.getRow(rowNum);

		Map<String, String> map = new HashMap<>();

		for (int i = 0; i < headerRow.getLastCellNum(); i++) {
			String key = formatter.formatCellValue(headerRow.getCell(i));
			String value = formatter.formatCellValue(dataRow.getCell(i));
			map.put(key, value);
		}
		return map;
	}

	/**
	 * Write data to Excel
	 */
	public void setCellData(String sheetName, int rowNum, int cellNum, String value, String path) throws IOException {

		Sheet sheet = workbook.getSheet(sheetName);
		Row row = sheet.getRow(rowNum);
		if (row == null) {
			row = sheet.createRow(rowNum);
		}

		Cell cell = row.createCell(cellNum);
		cell.setCellValue(value);

		FileOutputStream fos = new FileOutputStream(path);
		workbook.write(fos);
		fos.close();
	}

	/**
	 * Close workbook
	 */
	public void closeExcel() throws IOException {
		workbook.close();
	}
}
