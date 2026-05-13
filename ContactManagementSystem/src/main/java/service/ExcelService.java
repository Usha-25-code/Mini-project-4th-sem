package service;

import model.Contact;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.*;

public class ExcelService {

    private static final String FILE_PATH = "contacts.xlsx";

    // SAVE
    public static void saveContact(Contact c) throws Exception {
        File file = new File(FILE_PATH);
        Workbook workbook;
        Sheet sheet;

        if (file.exists()) {
            workbook = new XSSFWorkbook(new FileInputStream(file));
            sheet = workbook.getSheetAt(0);
        } else {
            workbook = new XSSFWorkbook();
            sheet = workbook.createSheet("Contacts");
        }

        int rowNum = sheet.getLastRowNum() + 1;
        Row row = sheet.createRow(rowNum);

        row.createCell(0).setCellValue(c.name);
        row.createCell(1).setCellValue(c.phone);
        row.createCell(2).setCellValue(c.email);

        FileOutputStream fos = new FileOutputStream(FILE_PATH);
        workbook.write(fos);
        fos.close();
        workbook.close();
    }

    // LOAD
    public static List<Contact> loadContacts() throws Exception {
        List<Contact> list = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) return list;

        Workbook workbook = new XSSFWorkbook(new FileInputStream(file));
        Sheet sheet = workbook.getSheetAt(0);

        for (Row row : sheet) {
            if (row.getCell(0) == null) continue;

            String name = row.getCell(0).getStringCellValue();
            String phone = row.getCell(1).getStringCellValue();
            String email = row.getCell(2).getStringCellValue();

            list.add(new Contact(name, phone, email));
        }

        workbook.close();
        return list;
    }

    // REWRITE
    public static void rewrite(List<Contact> contacts) throws Exception {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Contacts");

        int rowNum = 0;
        for (Contact c : contacts) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(c.name);
            row.createCell(1).setCellValue(c.phone);
            row.createCell(2).setCellValue(c.email);
        }

        FileOutputStream fos = new FileOutputStream(FILE_PATH);
        workbook.write(fos);
        fos.close();
        workbook.close();
    }
}