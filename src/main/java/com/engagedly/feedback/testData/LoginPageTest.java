package com.engagedly.feedback.testData;


import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.engagedly.feedback.base.TestBase;

import com.engagedly.feedback.pages.HomePage;
import com.engagedly.feedback.pages.LoginPage;

public class LoginPageTest  extends TestBase{
	LoginPage loginpage;
	HomePage homepage;
	LoginPageTest()
	{
		super();
	}
	
	
	@BeforeMethod
	public void setup()
	
	{
		initialization();
		loginpage = new LoginPage();	
	}
	
	@Test
	public void login()
	
	{
	
		homepage=loginpage.login(prop.getProperty("Email"),prop.getProperty("password"));
	}

}
