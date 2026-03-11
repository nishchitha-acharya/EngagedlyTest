package com.engagedly.feedback.base;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestBase {
	public static WebDriver driver; 
	public static Properties prop;
	
	public TestBase()
	{
		prop = new Properties();
		FileInputStream fp;
		try {
			fp = new FileInputStream("C:\\Users\\nischitha.dn\\eclipse-workspace\\EngagedlyTest\\src\\main\\java\\com\\engagedly\\feedback\\config\\config.properties");
			 prop.load(fp);;
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   
	}
	public static void initialization()
	{
		//System.setProperty("webdriver.chrome.driver","C:\\drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().pageLoadTimeout(40,TimeUnit.SECONDS);
		driver.manage().timeouts().implicitlyWait(40,TimeUnit.SECONDS);
		String url = prop.getProperty("url");
        driver.get(url);
	}
	
	

}
