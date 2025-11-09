package com.vtiger.Pages;

import com.vtiger.utils.CommomMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage

{ private  WebDriver driver;

    public HomePage(WebDriver driver)
    {
        this.driver= driver;
        PageFactory.initElements(driver,this);

    }
    @FindBy(linkText="New Lead")
    private WebElement lnk_NewLead;

    @FindBy(linkText="Leads")
    private WebElement lnk_Leads;

    @FindBy(linkText="Logout")
    private WebElement lnk_Logout;

    @FindBy(linkText="Home")
    private WebElement lnk_Home;


    public void clickOnNewLead()
    {
        //lnk_NewLead.click();;
        CommomMethods.clickElement(lnk_NewLead,"New link clicked successfully ");
    }
    public void Leads()
    {
        //lnk_Leads.click();;
        CommomMethods.clickElement(lnk_Leads,"Leads clicked successfully");
    }
    public void Logout()
    {
        //lnk_Logout.click();;
        CommomMethods.verifyElement(lnk_Logout, "logout Verified  successfully");
    }
    public void VerifyHome()
    {
        //lnk_Home.click();
        CommomMethods.verifyElement(lnk_Home,"home Verified successfully ");
    }


}
