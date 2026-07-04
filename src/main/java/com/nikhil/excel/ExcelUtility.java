package com.nikhil.excel;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtility {

    public static Object[][] getTestData(String sheetName) throws IOException {

        FileInputStream fis = new FileInputStream("testdata/UserData.xlsx");

        Workbook workbook = new XSSFWorkbook(fis);

        Sheet sheet = workbook.getSheet(sheetName);

        if (sheet == null) {
            workbook.close();
            fis.close();
            throw new RuntimeException("Sheet '" + sheetName + "' not found in Excel file.");
        }

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rows - 1][cols];

        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i < rows; i++) {

            Row row = sheet.getRow(i);

            for (int j = 0; j < cols; j++) {

                Cell cell = row.getCell(j);

                if (cell == null) {
                    data[i - 1][j] = "";
                } else {
                    data[i - 1][j] = formatter.formatCellValue(cell);
                }
            }
        }

        workbook.close();
        fis.close();

        return data;
    }
}