package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {

    private final Workbook workbook;

    public ExcelReader(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        this.workbook = new XSSFWorkbook(fis);
    }

    public Object[][] getSheetData(String sheetName) {
        Sheet sheet = workbook.getSheet(sheetName);
        DataFormatter fmt = new DataFormatter();
        int rows = sheet.getLastRowNum();
        int cols = sheet.getRow(0).getLastCellNum();

        Object[][] data = new Object[rows][cols];
        for (int r = 1; r <= rows; r++) {
            Row row = sheet.getRow(r);
            for (int c = 0; c < cols; c++) {
                data[r - 1][c] = (row != null && row.getCell(c) != null)
                        ? fmt.formatCellValue(row.getCell(c)) : "";
            }
        }
        return data;
    }
}
