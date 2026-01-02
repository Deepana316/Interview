package com.POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	
	
	    WebDriver driver;

	    @FindBy(xpath = "//input[@placeholder='Username']")
	    WebElement username;

	    @FindBy(xpath =  "//input[@placeholder='Password']")
	    WebElement password;

	    @FindBy(css = "button[type='submit']")
	    WebElement loginBtn;

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void login(String user, String pass) {
	        username.sendKeys(user);
	        password.sendKeys(pass);
	        loginBtn.click();
	    
	}


	

}
