package com.qa.opencart.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtil {
	public static final String TEST_DATA_SHEET_PATH = ".\\src\\test\\resources\\testdata\\OpenCartTestData.xlsx";//This will work only with Microsoft Excel .xlsx file. Will not work with any other excel
	
	public static Workbook book;//Static reference for WorkBook
	public static Sheet sheet;//import the sheet from Apache poi ss user
	
	public static Object[][] getTestData(String sheetName) {//sheetname is register
		
	Object data[][] = null;
		try {
			FileInputStream ip = new FileInputStream(TEST_DATA_SHEET_PATH);//Create the object of the FileInoutStream and give the location of your datasheet variable path
			//This FileInoutStream will make the connection with the excel file. Data is available in this FileInputStream
			
			
			book = WorkbookFactory.create(ip);//Supply the fileinputStream object reference here. This will create one excel kind of data in the memory
		//Use one more class WorkBookFactory.WorkBookFactory is coming from Apache POI API
		//Any kind of exception coming add one more catch clause here
		//This WorkBookFactory is giving the Workbook reference, so one Workbook reference we are creating in the beginning
		//Store the return from WorkBook in the reference
		//.create method will give you the Workbook which means WorkbookFactory.craetye(ip) will give the entire workbook created including the sheets
		
			sheet = book.getSheet(sheetName);//sheetName refers to the register sheet created with the data. .getsheet method gives the sheet in which we have the data
		
			
			//In the register sheet we have to pick the data in the form of rows and columns
			//Before creating the rows and columns we have to create a two dimensional object array also
			data = new Object[sheet.getLastRowNum()][sheet.getRow(0).getLastCellNum()];//New 2 dimensional Object array. Declaredthe array as null in the beginning
			//LastactiveRowNum is 4. 4 will be given to the first variable, the first row is always representing the column number and the last column number which is 5
			//data = new Object[4][5];//cannot hard code
			//This is the 2 dimensional object array, but it is a blank array
			
			for(int i = 0; i < sheet.getLastRowNum(); i++) {//for row count
				
				for(int j = 0; j < sheet.getRow(0).getLastCellNum(); j++) {//for column count
					
										 
					data[i][j] = sheet.getRow(i+1).getCell(j).toString();//i+1 is start from 2nd row since the first row is column name; j = 0 (the 1st column) - pick the data from (2,0) and convert to String
					//and store it in data[i][j], so data[0][0] the first data from excel will be stored in the array
				}
			}
		} catch (FileNotFoundException e) {
				e.printStackTrace();
		} catch (InvalidFormatException e) {
				e.printStackTrace();
		} catch (IOException e) {
				e.printStackTrace();
		}
		
		return data;//The return type of this method is Object array
	}

}
