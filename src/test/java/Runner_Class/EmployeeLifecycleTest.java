package Runner_Class;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.POM_Class.AddEmployeePage;
import com.POM_Class.DashboardPage;
import com.POM_Class.EmployeeDetailsPage;
import com.POM_Class.LoginPage;
import com.Utilites.Base_Class;
//import com.aventstack.extentreports.util.Assert;
import com.fasterxml.jackson.databind.deser.Deserializers.Base;

import API.API_Utilities;
import API.JsonUtils;
import io.restassured.response.Response;

public class EmployeeLifecycleTest extends Base_Class {
	
	
	

    @Test
    public void employeeLifecycleTest() {

        Map<String, String> data = JsonUtils.readEmployeeData();

        String firstName = data.get("firstName");
        String lastName = data.get("lastName");
        String employeeId = data.get("employeeId");
        String jobTitle = data.get("jobTitle");
        String employmentStatus = data.get("employmentStatus");

        // Login
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        DashboardPage dashboard = new DashboardPage(driver);
        Assert.assertTrue(dashboard.isDashboardDisplayed(),
                "Login failed - Dashboard not visible");

        // Add Employee (✅ FIXED PARAMETER)
        AddEmployeePage addEmp = new AddEmployeePage(driver);
        addEmp.addEmployee(firstName, lastName, employeeId);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement personalDetails = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[text()='Personal Details']")));

        Assert.assertTrue(personalDetails.isDisplayed(),
                "Employee creation failed");

        // Edit Employee (can extend later with jobTitle & employmentStatus)
        EmployeeDetailsPage details = new EmployeeDetailsPage(driver);
        details.updateJobDetails();

        // API Validation
        Response response = API_Utilities.getEmployee();
        Assert.assertEquals(response.getStatusCode(), 200,
                "API validation failed");

        // Logout
        driver.findElement(By.cssSelector(".oxd-userdropdown-tab")).click();
        driver.findElement(By.linkText("Logout")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("login"),
                "Logout failed");
    }
	}







