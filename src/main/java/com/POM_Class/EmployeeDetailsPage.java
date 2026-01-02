package com.POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeeDetailsPage {
	

	    WebDriver driver;

	    @FindBy(xpath = "//a[text()='Job']")
	    WebElement jobTab;

	    @FindBy(xpath = "//button[text()=' Edit ']")
	    WebElement editBtn;

	    @FindBy(xpath = "//label[text()='Job Title']/../following-sibling::div//div")
	    WebElement jobTitleDropdown;

	    @FindBy(xpath = "//label[text()='Employment Status']/../following-sibling::div//div")
	    WebElement employmentStatusDropdown;

	    @FindBy(xpath = "//button[@type='submit']")
	    WebElement saveBtn;

	    public EmployeeDetailsPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public void updateJobDetails() {
	        jobTab.click();
	        editBtn.click();
	        jobTitleDropdown.click();
	        employmentStatusDropdown.click();
	        saveBtn.click();
	    }
	}

