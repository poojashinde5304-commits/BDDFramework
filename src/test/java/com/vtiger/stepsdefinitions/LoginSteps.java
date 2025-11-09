package com.vtiger.stepsdefinitions;

import com.vtiger.Pages.HomePage;
import com.vtiger.Pages.LeadPage;
import com.vtiger.Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginSteps extends baseSteps {
     // below statement to call login page


    @Given("user should be on login page")
    public void user_should_be_on_login_page()
    {
        driver = new ChromeDriver();
        driver.get("http://localhost:100");
         loginPage = new LoginPage(driver);
         homePage= new HomePage(driver);
         loginPage= new LoginPage(driver);

    }
    @When("user enters valid credentials")
    public void user_enters_valid_credentials()
    {
        //driver.findElement(By.name("user_name")).sendKeys("admin");
        //driver.findElement(By.name("user_password")).sendKeys("admin");
        //driver.findElement(By.name("login")).click();
        loginPage.login("admin","admin");

    }
    @Then("user should navigated to home page")
    public void user_should_navigated_to_home_page()
    {
        driver.findElement(By.linkText("Home")).isDisplayed();
       homePage.verifyHome();

    }
    @Then("user can see the logout option")
    public void user_can_see_the_logout_option()
    {
        driver.findElement(By.linkText("Logout")).isDisplayed();
        homePage.verifyLogout();
    }

    // invalid login steps

    @When("user enters invalid credentials")
    public void user_enters_invalid_credentials()
    {
        //driver.findElement(By.name("user_name")).sendKeys("admin12");
        //driver.findElement(By.name("user_password")).sendKeys("admin123");
        //driver.findElement(By.name("login")).click();
        loginPage.login("Admin12","Admin123");
    }
    @Then("user should navigated to login page")
    public void user_should_navigated_to_login_page()
    {
        driver.findElement(By.linkText("Login")).isDisplayed();
    }
    @Then("user can see the error message")
    public void user_can_see_the_error_message()
    {
        //driver.findElement(By.linkText("Login")).isDisplayed();
        loginPage.verifyUsername();
    }

    @Then("close browser")
    public void close_browser()
    {
        driver.quit();
    }

    @When("user enters invalid credentials userid as {string} and password as {string}")
    public void user_enters_invalid_credentials_userid_as_and_password_as(String uid, String pwd)
    {
        //driver.findElement(By.name("user_name")).sendKeys(uid);
        //driver.findElement(By.name("user_password")).sendKeys(pwd);
        //driver.findElement(By.name("login")).click();
        loginPage.verifyErrorMsg();
    }





}
