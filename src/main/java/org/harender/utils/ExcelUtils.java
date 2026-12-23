package org.harender.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Reads test rows from Excel (.xlsx) files using Apache POI 6.0.1.
 * Automatically generates a sample LoginData.xlsx file on the first run.
 */
public class ExcelUtils {

    public static List<Object[]> getSheetData(String filePath, String sheetName) {
        createSampleExcelIfMissing(filePath);
        List<Object[]> dataRows = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            DataFormatter formatter = new DataFormatter();

            int totalRows = sheet.getPhysicalNumberOfRows();
            int totalCols = sheet.getRow(0).getPhysicalNumberOfCells();

            // Start from row index 1 to skip the header row
            for (int r = 1; r < totalRows; r++) {
                Row row = sheet.getRow(r);
                if (row == null) continue;

                Object[] rowValues = new Object[totalCols];
                for (int c = 0; c < totalCols; c++) {
                    Cell cell = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    rowValues[c] = formatter.formatCellValue(cell).trim();
                }
                dataRows.add(rowValues);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel sheet: " + filePath, e);
        }
        return dataRows;
    }

    private static void createSampleExcelIfMissing(String filePath) {
        File file = new File(filePath);
        if (file.exists()) return;

        try (Workbook workbook = new XSSFWorkbook()) {
            Files.createDirectories(Paths.get(file.getParent()));
            Sheet sheet = workbook.createSheet("LoginTests");

            Object[][] rows = {
                    {"Username", "Password", "ExpectedMessage", "IsValid"},
                    {"tomsmith", "SuperSecretPassword!", "You logged into a secure area!", "true"},
                    {"invalidUser", "SuperSecretPassword!", "Your username is invalid!", "false"},
                    {"tomsmith", "wrongPass123", "Your password is invalid!", "false"}
            };

            for (int r = 0; r < rows.length; r++) {
                Row row = sheet.createRow(r);
                for (int c = 0; c < rows[r].length; c++) {
                    row.createCell(c).setCellValue(rows[r][c].toString());
                }
            }

            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to auto-create sample Excel file", e);
        }
    }
}
