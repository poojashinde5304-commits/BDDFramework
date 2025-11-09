package com.vtiger.Pages;

import com.vtiger.utils.CommomMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeadPage {
    private WebDriver driver;

    public LeadPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "lastname")
    private WebElement tb_lastname;


     @FindBy(xpath ="//input[@name='company']")
    private WebElement tb_company;

    @FindBy(name = "button")
    private WebElement btn_button;

    public void createlead(String lname, String company)
    {
        setlastname(lname);
        setcompanyname(company);
        clicksave();
    }


    public void setlastname(String lname)
    {
       // tb_lastname.sendKeys(lname);
        
    }
    public void setcompanyname(String company)
    {
        tb_company.sendKeys(company);
    }
    public void clicksave()
    {
        btn_button.click();
    }
}