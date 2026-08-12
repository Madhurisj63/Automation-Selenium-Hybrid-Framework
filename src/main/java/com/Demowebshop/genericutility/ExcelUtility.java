package com.Demowebshop.genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;



public class ExcelUtility {
	Workbook wb;
	public final String filePathRegister="./src/test/resources/TestScriptData/Register-Test-Data.xlsx";
         //read data from cell
	public String readDataFromSpecificCell(String filePath, String sheetName, int rowIndex, int cellIndex) throws EncryptedDocumentException, FileNotFoundException, IOException {
		wb=WorkbookFactory.create(new FileInputStream(filePath));
		DataFormatter format=new DataFormatter();
		return format.formatCellValue(wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex));
	}
	
	public Object[][] getExcelFromsheet( String sheetName){
		Object[][] data=null;
		try(FileInputStream fis=new FileInputStream(filePathRegister);
				Workbook wb=WorkbookFactory.create(fis);) {
			     Sheet sh=wb.getSheet(sheetName);
			    int rowCount = sh.getPhysicalNumberOfRows();
			    int coloumCount= sh.getRow(0).getPhysicalNumberOfCells();
			    data=new Object[rowCount-1][coloumCount-1];
			    DataFormatter format=new DataFormatter();
			    
			    for(int i=1; i<rowCount; i++) {
			    	Row rh=sh.getRow(i);
			    	for(int j=1; j < coloumCount; j++) {
			    		data[i-1][j-1]=format.formatCellValue(rh.getCell(j));
			    	}
			    	
			    }
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}
}
