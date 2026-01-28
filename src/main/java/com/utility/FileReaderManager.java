package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.junit.Assert;

public class FileReaderManager {
	
	private static FileInputStream fileInputStream;
	private static Properties property;
	
	public static void setProperty()  {
		try {
		File file = new File("C:\\Users\\gauth\\eclipse-workspace\\NaukriProject\\src\\main\\resources\\TestDataForNaukri.properties");
		fileInputStream = new FileInputStream(file);
		property = new Properties();
		property.load(fileInputStream);
		
		}catch(FileNotFoundException e) {
			Assert.fail("ERROR OCCURED : FILE LOADING");
		}catch(Exception e) {
			Assert.fail("ERROR OCCURED : FILE READING ");
		}
	}

	public static String getProperty(String value) {
		setProperty();
		String data = property.getProperty(value);
		return data;
		
	}
	public static void main(String[] args) {
		System.out.println(getProperty("skillsUsed"));
	}
}
