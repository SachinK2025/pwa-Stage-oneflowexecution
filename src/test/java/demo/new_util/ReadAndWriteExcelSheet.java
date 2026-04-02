package demo.new_util;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;


public class ReadAndWriteExcelSheet {
    public ReadAndWriteExcelSheet() {
        // Constructor for initializing ReadAndWriteExcelSheet class
    }

    public void main(String[] args) throws Exception {
        XSSFWorkbook workbook;
        XSSFSheet sheet;
        XSSFRow row;
        XSSFCell cell;
        String path = "src/SampleData.xlsx";
        FileInputStream fileInputStream = new FileInputStream(path);
        workbook = new XSSFWorkbook(fileInputStream);
        sheet = workbook.getSheet("Employees");
        row = sheet.getRow(1);
        cell = row.getCell(1);
        XSSFCell adamsCell = sheet.getRow(2).getCell(0);
        System.out.println("Before " + adamsCell);

        adamsCell.setCellValue("Jaz");

        System.out.println("After: " + adamsCell);

        for (int i = 0; i < sheet.getPhysicalNumberOfRows(); i++) {
            if (sheet.getRow(i).getCell(0).toString().equals("Steven")) {
                System.out.println("Before " + sheet.getRow(i).getCell(0));
                sheet.getRow(i).getCell(0).setCellValue("Tom");
                System.out.println("After " + sheet.getRow(i).getCell(0));
            }
        }

        FileOutputStream fileOutputStream = new FileOutputStream(path);
        workbook.write(fileOutputStream);
        fileInputStream.close();
        fileOutputStream.close();
        workbook.close();
    }

    public void readExcel() throws Exception {
        File file = new File("src/SampleData.xlsx");
        System.out.println(file);
        FileInputStream fileInputStream = new FileInputStream(file);
        XSSFWorkbook workbook = new XSSFWorkbook(fileInputStream);
        XSSFSheet sheet = workbook.getSheet("Employees");
        sheet.getRow(2).getCell(1);
        System.out.println(sheet.getRow(2).getCell(1));
        int usedRows = sheet.getPhysicalNumberOfRows();
        int lastUsedRow = sheet.getLastRowNum();
        for (int rowNum = 0; rowNum < usedRows; rowNum++) {
            if (sheet.getRow(rowNum).getCell(0).toString().equals("Neena")) {
                System.out.println(sheet.getRow(rowNum).getCell(0));
            }
        }
        for (int rowNum = 0; rowNum < usedRows; rowNum++) {
            if (sheet.getRow(rowNum).getCell(0).toString().equalsIgnoreCase("Neena")) {
                System.out.println(sheet.getRow(rowNum).getCell(1));
            }
        }
    }
}

