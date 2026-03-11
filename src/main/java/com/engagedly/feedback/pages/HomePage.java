package com.engagedly.feedback.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.engagedly.feedback.base.TestBase;

public class HomePage  extends TestBase {
	
	@FindBy(xpath="//a[@data-value=\"feedback\"]")
	 WebElement feedbackLink;
	
	
	public HomePage() {
		PageFactory.initElements(driver, this);
	}
	public boolean FeedbackLink()
	{
		return feedbackLink.isDisplayed();
	}
	public FeedbackPage feedbacklinkClick() {
		feedbackLink.click();
		return new FeedbackPage();
	}
	
}
