package dataReader;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
public class GetExcelData {
 
    static public Object[][] dataFromExcel(String sheetName) throws IOException {
 
        String filePath = "src\\test\\resources\\CreateLead.xlsx";
 
        try (FileInputStream fis = new FileInputStream(filePath);
             XSSFWorkbook wb = new XSSFWorkbook(fis)) {
 
            XSSFSheet sheet = wb.getSheet(sheetName);
            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }
 
            int rowCount = sheet.getPhysicalNumberOfRows();
            int colCount = sheet.getRow(0).getLastCellNum();
 
            Object[][] data = new Object[rowCount - 1][colCount];
 
            DataFormatter formatter = new DataFormatter();
            FormulaEvaluator evaluator = wb.getCreationHelper().createFormulaEvaluator();
 
            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
 
                    if (row == null) {
                        data[i - 1][j] = "";
                        continue;
                    }
 
                    Cell cell = row.getCell(j);
 
                    if (cell == null) {
                        data[i - 1][j] = "";
                    } else {
                        // Get value in human-readable format (Excel-like)
                        String cellValue = formatter.formatCellValue(cell, evaluator);
                        data[i - 1][j] = cellValue;
                    }
                }
            }
 
            return data;
        }
    }
    public static void writeCellData(String sheetName, int rowNum, int colNum, String value)
            throws IOException {

        String filePath = "src\\test\\resources\\Created_Lead.xlsx";

        try (FileInputStream fis = new FileInputStream(filePath);
             XSSFWorkbook wb = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = wb.getSheet(sheetName);

            if (sheet == null) {
                throw new RuntimeException("Sheet not found: " + sheetName);
            }

            Row row = sheet.getRow(rowNum);

            if (row == null) {
                row = sheet.createRow(rowNum);
            }

            Cell cell = row.getCell(colNum);

            if (cell == null) {
                cell = row.createCell(colNum);
            }

            cell.setCellValue(value);

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                wb.write(fos);
            }
        }
    }
}
 