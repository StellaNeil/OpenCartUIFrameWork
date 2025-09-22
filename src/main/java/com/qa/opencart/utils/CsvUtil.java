package com.qa.opencart.utils;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

public class CsvUtil {
	
	private static final String CSV_PATH = ".\\src\\test\\resources\\testdata\\";
	
	private static List<String[]> rows;
	
	public static Object[][] csvData(String csvName) {//This is a method that returns 2D object array and the csv file name is supplied. The @Test for this csv method for register is in RegisterPagetest
		
	//public static Object[][] getCsvTestData(String csvName) {//This method name has to match with the @dataprovider return name.
	//String csvFile = CSV_PATH + csvName + ".csv";
		
		String csvFile = CSV_PATH;
		
		CSVReader reader;
		
		try {
			reader = new CSVReader(new FileReader(csvFile));//Object of CSV Reader is created. This is a CSV Reader class which is coming from the csv dependency that we added coming from open csv
			//This csv Reader says that you have to give me the file reader object of that particular file. So we are writing the new FileReader and 
			//whatever file we are giving the complete csv file path  in the String csvFile + csv FileName . It will look like .\\src\\test\\resources\\testdata\\register.csv.
			//The file path is given to the CSVReader
			rows = reader.readAll();//This will read all the rows in the file. Only rows are available in the csv file and no columns and store it in the rows variable
			//readAll method gives List<String>[]-List of string array. rows is List of String of arrays as declared above
			reader.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (CsvException e) {
			e.printStackTrace();
		}
		
		//Our target is that We have to ultimately return the 2D object array and the csVData method will be called by the data provider and data provider only returns 2D object arrays
		
		Object[][] data = new Object[rows.size()][];//Create a fresh object array and the column part is kept blank.We are getting the number of rows with rows.size() method
		
		for (int i = 0; i< rows.size(); i++) {//Iterate and fill the entire data array and return
			data[i] = rows.get(i);
		}
		return data;// 2D object array will be returned
	}

}
