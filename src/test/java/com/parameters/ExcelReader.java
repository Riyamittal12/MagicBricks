package com.parameters;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	//Scenerio from Excel file
	public String[] getCred(int sheetno, int rowno) throws IOException {
		File file = new File(
				"C:\\Users\\rimittal\\Documents\\eclipse-workspace\\GroupProject\\src\\test\\resource\\ExcelData\\Data.xlsx");
		FileInputStream fis = new FileInputStream(file);
		// create workbook
		Workbook work = new XSSFWorkbook(fis);
		// read sheet
		Sheet sheet = work.getSheetAt(sheetno);
		Row row = sheet.getRow(rowno);
		Cell cell1 = row.getCell(0);
		Cell cell2 = row.getCell(1);
		String[] data = new String[2];
		data[0] = cell1.getStringCellValue();
		data[1] = cell2.getStringCellValue();
		work.close();
		return data;
	}
	//Data Table
	public String[] LoginReader(String filename) throws IOException {
		String filepath="C:\\Users\\rimittal\\Documents\\eclipse-workspace\\GroupProject\\src\\test\\resource\\ExcelData\\"+filename;
		String[] cred=new String[2];
		FileInputStream fis=new FileInputStream(filepath);
		XSSFWorkbook work=new XSSFWorkbook(fis);
		Sheet sheet=work.getSheetAt(0);
		cred[0]=sheet.getRow(1).getCell(0).getStringCellValue();
		cred[1]=sheet.getRow(1).getCell(1).getStringCellValue();
		return cred;
		
	}
}
