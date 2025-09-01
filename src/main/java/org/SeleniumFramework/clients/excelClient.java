package org.SeleniumFramework.clients;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;


public class excelClient {
private static Workbook workbook;
private static Sheet sheet;

public static void loadExcel(String filePath,String sheetName) throws IOException {
    filePath = "D:\\SeleniumFramework\\testdata\\TestData.xlsx";
    FileInputStream file = new FileInputStream(filePath);
    workbook = new XSSFWorkbook(file);
    sheet = workbook.getSheet(sheetName);
}
public static String getCellData(int row , int col){
 Cell cell = sheet.getRow(row).getCell(col);
 if(cell.getCellType() == CellType.STRING){
     return cell.getStringCellValue();
 } else if(cell.getCellType() == CellType.NUMERIC){
     return String.valueOf((int) cell.getNumericCellValue());
 }
 return null;
}

public static int getRowCount(){
    return sheet.getPhysicalNumberOfRows();
}

    public static int getColCount(){
        XSSFRow row = (XSSFRow) sheet.getRow(0);
        int colNum = row.getLastCellNum();
        return colNum;
    }

        public static HashMap<String, String> getExcelData(String filePath, String sheetName,String testCaseName) {
            Sheet sheet = workbook.getSheet(sheetName);
            Row headerRow = sheet.getRow(0);
            String value="";

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                HashMap<String, String> map = new HashMap<>();
                DataFormatter formatter = new DataFormatter();
                String cellValue = formatter.formatCellValue(row.getCell(0));
                if (cellValue.equalsIgnoreCase(testCaseName)) {
                    for (int j = 1; j < row.getLastCellNum(); j++) {
                        String key = headerRow.getCell(j).getStringCellValue();
                         value = formatter.formatCellValue(row.getCell(j));

                        map.put(key, value);

                    }
                    return map;
                }
            }

            return null;
        }




public static void closeExcel() throws IOException{
    workbook.close();
}

}
