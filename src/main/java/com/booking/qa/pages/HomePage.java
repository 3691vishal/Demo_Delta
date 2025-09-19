package com.booking.qa.pages;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.booking.qa.base.TestBase;

public class HomePage extends TestBase {
	
	//PageFactory - OR
	@FindBy(xpath="//a[@class='btn btn-primary btn-lg']")
			WebElement BookNowBtn;
	
	//SRBookNowBtn
	@FindBy(xpath="//*[@id=\"rooms\"]/div/div[2]/div[1]/div/div[3]/a")
			WebElement SingleRBookNowBtn;
	
	//DRBookNowBtn
	@FindBy(xpath="//*[@id=\"rooms\"]/div/div[2]/div[2]/div/div[3]/a")
		WebElement DoubleRBookNowBtn;
		
	//SRBookNowBtn
	@FindBy(xpath="//*[@id=\"rooms\"]/div/div[2]/div[3]/div/div[3]/a")
		WebElement SuiteRBookNowBtn;
	
	//Initializing page elements
	public HomePage() {
		PageFactory.initElements(driver, this);
		
	}
	
//Action
	public String validatePageTitle() {
		return driver.getTitle();
	}
	
	public SingleRoomPage ClickSingleRBookNowBtn() {
		SingleRBookNowBtn.click(); 
		
		return new SingleRoomPage();
	}
	
/*	public DoubleRoomPage ClickDoubleRBookNowBtn() {
		DoubleRBookNowBtn.click();
		
		return new DoubleRoomPage();
	}
	
	public SuiteRoomPage ClickSuiteRBookNowBtn() {
		SuiteRBookNowBtn.click();
		
		return new SuiteRoomPage();
	}
	*/
	public void validateBookNowSection() {
		//any code
	}

}
