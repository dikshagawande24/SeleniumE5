package com.crm.FileUtitlity;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class ReadFromExcel {

	@DataProvider(name = "loginData")
	public Object[][] sender() throws EncryptedDocumentException, IOException{
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\OrangeHRM Manual Testing.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Login");
		int row = sh.getPhysicalNumberOfRows();
		int column = sh.getRow(0).getPhysicalNumberOfCells();
		Object[][] obj = new Object[row-1][column];
		for (int i = 1; i < row; i++) {         
            for (int j = 0; j < column; j++) {
                obj[i - 1][j] = sh.getRow(i).getCell(j).toString();
            }
        }
		wb.close();
		return obj;
	}
}
