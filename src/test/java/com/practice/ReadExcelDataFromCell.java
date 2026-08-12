package com.practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcelDataFromCell {

	public static void main(String[] args) throws EncryptedDocumentException , IOException{
		//object file
		File file=new File("C:\\Users\\Admin\\Desktop\\selenium read data fromexcel.xlsx");
		//create object fileinputstream
		FileInputStream fis=new FileInputStream(file);
		//to open a workbook by the compiler
		Workbook wb=WorkbookFactory.create(fis);
		//open sheet
		Sheet sh = wb.getSheet("customerDetails");
		//access a row
		Row rh = sh.getRow(1);
		//Access a cell
		Cell cellvalue1 = rh.getCell(1);
		Cell cellvalue2 = rh.getCell(2);
		Cell cellvalue3 = rh.getCell(3);
		
		//fetch the value of the cell as string
		String customername = cellvalue1.getStringCellValue();
		//contact
		String customercontact = cellvalue2.toString();
		//double customercontact = cellvalue2.getNumericCellValue();
		//address
		String customeraddress = cellvalue3.getStringCellValue();
		
		System.out.println("Contact of the customer is : "+customercontact);
		System.out.println("Name of the customer is : "+customername);
		System.out.println("Address of the customer is : "+customeraddress);
		//close the open workbook
		wb.close();
		
		
		
		
		

	}

}
