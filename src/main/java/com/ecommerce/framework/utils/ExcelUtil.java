package com.ecommerce.framework.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
     public static String getCellData(String sheetName, String rowName, int columnNumber) {
        String filePath = "src/test/resources/TestData/TestData.xlsx";

        try (
            FileInputStream fileInputStream = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(fileInputStream)) 
            {

            Sheet sheet = workbook.getSheet(sheetName);

            for (Row row : sheet) {

                Cell rowNameCell = row.getCell(0);

                if (rowNameCell != null &&
                        rowNameCell.toString().equalsIgnoreCase(rowName)) {

                    Cell valueCell = row.getCell(columnNumber);

                    if (valueCell != null) {
                        return valueCell.toString();
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Unable to read Excel data", e);
        }

        return null;
    }

   public static int getRowCount(String sheetName) {

    String filePath = "src/test/resources/TestData/TestData.xlsx";

    try (
        FileInputStream fileInputStream = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fileInputStream)
    ) {

        Sheet sheet = workbook.getSheet(sheetName);

        return sheet.getLastRowNum();

    } catch (IOException e) {
        throw new RuntimeException("Unable to read Excel data", e);
    }
    }
}
