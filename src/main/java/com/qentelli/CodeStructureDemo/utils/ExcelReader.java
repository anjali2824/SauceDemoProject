package com.qentelli.CodeStructureDemo.utils;


import java.io.InputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	public static Object[][] getExcelData(String filename, String sheetName){
		Object[][] data;
		try {
			InputStream inputStream =ExcelReader.class.getClassLoader().getResourceAsStream("testdata/" + filename);
			XSSFWorkbook workbook=new XSSFWorkbook(inputStream);
			XSSFSheet sheet=workbook.getSheet(sheetName);
			int rowCount=sheet.getPhysicalNumberOfRows();
			int columnCount=sheet.getRow(0).getLastCellNum();
			
			data=new Object[rowCount-1][columnCount];
			DataFormatter formatter=new DataFormatter();
			
			for(int i=1;i<rowCount;i++) {
				for(int j=0;j<columnCount;j++) {
					data[i-1][j]=formatter.formatCellValue(sheet.getRow(i).getCell(j));
				}
			}
			
			workbook.close();
			
		} catch(Exception e) {
			throw new RuntimeException("unable to read excel");
		}
		return data;
	}
}
