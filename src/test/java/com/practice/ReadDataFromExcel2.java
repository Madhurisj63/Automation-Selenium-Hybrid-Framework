package com.practice;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel2 {

	public static void main(String[] args) {
		//create object  of file
		File file=new File("C:\\Users\\Admin\\Desktop\\selenium read data fromexcel.xlsx");
		//to ensure of the file is unavailable
		//the exception
		try {
			Workbook wb = WorkbookFactory.create(new FileInputStream(file));
			Sheet sh = wb.getSheet("customerDetails");
			DataFormatter format=new DataFormatter();
		
			for(Row rw : sh) {
			Cell cl=rw.getCell(2);
			String data = format.formatCellValue(cl);
			System.out.println(data);
					
				
			}
		}catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
