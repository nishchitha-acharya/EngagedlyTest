package com.engagedly.feedback.pages;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.engagedly.feedback.base.TestBase;

public class LoginPage extends TestBase {
	
	
		@FindBy(name="user[user_name]")
		WebElement loginEmail;
		
		@FindBy(name="user[password]")
		WebElement password;
		
		@FindBy(className ="signin-btn")
		WebElement loginBtn;
		
		public LoginPage() {
			PageFactory.initElements(driver, this);
		}
		public HomePage login(String eml, String pw) {
			loginEmail.sendKeys(eml);
			password.sendKeys(pw);
			loginBtn.click();
			return new HomePage();
		}

	}


