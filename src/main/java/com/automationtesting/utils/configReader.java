package com.automationtesting.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class configReader {
	private static Properties prop;
public static Properties initProperties() {
	 prop=new Properties();
	try {
		FileInputStream file=new FileInputStream("C:\\Users\\vikra\\eclipse-workspace\\Automation\\src\\main\\resources\\config.properties");
		prop.load(file);
	} catch (IOException e) {
		// TODO: handle exception
e.printStackTrace();
	}
	return prop;
}
public static String propertyvalue(String key) {
	return prop.getProperty(key);
}

}
