package com.booking.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.booking.qa.base.TestBase;

public class SingleRoomPage extends TestBase{
	
//WebElements	
	@FindBy(css = "li.breadcrumb-item.active")
	private WebElement BreadCrumbSinglePageHeader;
	
	@FindBy(xpath="//h1[@class='fw-bold mb-2']")
	private WebElement SinglePageHeader;
	
	@FindBy(xpath="//form//div[@class='rbc-month-view' and @aria-label='Month View']")
	private WebElement CalenderTable;
	
	//Single ReserveButton-Calender
	@FindBy(xpath="//button[@id='doReservation']")
	WebElement Reservationbtn;
	
	//Single FornReserveButton-Form
	@FindBy(xpath="//button[@class='btn btn-primary w-100 mb-3']")
		WebElement FormReservationbtn;
	
	//Single FornCancelButton-Form
	@FindBy(xpath="btn btn-secondary w-100 mb-3")
			WebElement FormCancelbtn;
	
	//Form elements
	@FindBy(xpath="//input[@name='firstname']")
	WebElement FirstName;	
	
	@FindBy(xpath="//input[@name='lastname']")
	WebElement LastName;
	
	@FindBy(xpath="//input[@name='email']")
	WebElement Email;
	
	@FindBy(xpath="//input[@name='phone']")
	WebElement Phone;
	
//BookingConfirmedbox
	@FindBy(xpath="//h2[contains(text(),'Booking Confirmed')]")
	WebElement BookingConfirm;
	
//validation Messages
	@FindBy(xpath="//li[contains(text(),'must not be empty')]")
	WebElement ErrorValidationCheck_1;
	
	@FindBy(xpath="//li[contains(text(),'size must be between 3 and 30')]")
	WebElement ErrorValidationCheck_2;
	
	@FindBy(xpath="//li[contains(text(),'Firstname should not be blank')]")
	WebElement ErrorValidationCheck_3;
	
	@FindBy(xpath="//li[contains(text(),'size must be between 11 and 21')]")
	WebElement ErrorValidationCheck_4;
	
	@FindBy(xpath="//li[contains(text(),'Lastname should not be blank')]")
	WebElement ErrorValidationCheck_5;
	
	@FindBy(xpath="//li[contains(text(),'size must be between 3 and 18')]")
	WebElement ErrorValidationCheck_6;
	
	
	
	
//Initializing page elements
	public SingleRoomPage() {
			PageFactory.initElements(driver, this);
			
		}
	
//ACTIONS
	
	//TC 4.1
	public String singlePageURLValidation(String link) {
		return driver.getCurrentUrl();
	}
	
	//TC4.2	
	public String singlePageHeaderValidation() {
		return SinglePageHeader.getText();
	}
	
	//TC4.3
	public String CalenderTableValidation() {
		return CalenderTable.getText();
	} 
	
	public String findElement(WebElement calenderTable2) {
		// TODO Auto-generated method stub
		return null;
	}
	
	//TC7	
	public void formFillingAndClick(String username, String surname, String email, String number) {
		FirstName.sendKeys(username);
		LastName.sendKeys(surname);
		Email.sendKeys(email);
		Phone.sendKeys(number);
		
	}
	
	public boolean ErrorValidationCheck_1() {
		return ErrorValidationCheck_1.isDisplayed();
		}
	public boolean ErrorValidationCheck_2() {
		return ErrorValidationCheck_2.isDisplayed();
		}	
	public boolean ErrorValidationCheck_3() {
			return ErrorValidationCheck_3.isDisplayed();
		}	
	public boolean ErrorValidationCheck_4() {
				return ErrorValidationCheck_4.isDisplayed();
		}		
	public boolean ErrorValidationCheck_5() {
					return ErrorValidationCheck_5.isDisplayed();
	}				
		
		
	}
	

