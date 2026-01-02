package com.POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddEmployeePage {
	
	
	

    WebDriver driver;

    @FindBy(xpath = "//span[text()='PIM']")
    WebElement pimMenu;

    @FindBy(xpath = "//a[text()='Add Employee']")
    WebElement addEmployee;

    @FindBy(name = "firstName")
    WebElement firstName;

    @FindBy(name = "lastName")
    WebElement lastName;

    // ✅ MISSING FIELD – NOW ADDED
    @FindBy(xpath = "//label[text()='Employee Id']/../following-sibling::div/input")
    WebElement employeeIdField;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement saveBtn;

    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void addEmployee(String fName, String lName, String empId) {
        pimMenu.click();
        addEmployee.click();

        firstName.sendKeys(fName);
        lastName.sendKeys(lName);

        employeeIdField.clear();
        employeeIdField.sendKeys(empId);

        saveBtn.click();
    }

	    

}
