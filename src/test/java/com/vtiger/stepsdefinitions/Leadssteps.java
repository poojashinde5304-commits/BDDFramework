package com.vtiger.stepsdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.util.Map;

// Step parameterization concept important

public class Leadssteps extends baseSteps
{
    @Given("user needs to click on new lead link fill the mandatory field and save")
    public void user_needs_to_click_on_new_lead_link_fill_the_mandatory_field_and_save(io.cucumber.datatable.DataTable dataTable)
    {
        List<Map<String,String>> dt= dataTable.asMaps(String.class, String.class);
        for(int i=0;i<dt.size();i++)
        {
           /* driver.findElement(By.linkText("New lead")).click();
            driver.findElement(By.name("lastname")).sendKeys(dt.get(i).get("lastname"));
            driver.findElement(By.name("company")).sendKeys(dt.get(i).get("company"));
            driver.findElement(By.name("button")).click();

            */

            homePage.clickOnNewLead();
            leadPage.createlead(dt.get(i).get("lastname"),dt.get(i).get("company"));
        }

    }
    @Then("click on logout close the browser")
    public void click_on_logout_close_the_browser()
    {
        //driver.findElement(By.linkText("logout")).click();
        //driver.quit();
        homePage.Logout();
        driver.quit();

    }
}
