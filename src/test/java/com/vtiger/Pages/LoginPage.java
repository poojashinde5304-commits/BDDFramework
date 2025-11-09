package com.vtiger.Pages;

import com.vtiger.utils.CommomMethods;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage
{   private WebDriver driver;

    public LoginPage(WebDriver driver)
    {
        this.driver= driver;
        PageFactory.initElements(driver,this);
    }

   /* String tb_username = "user_name";  // 1 Approach
    String tb_password = "password";
    String btn_login   =  "login";


    By tb_username =By.name("user_name");   // 2 Approach
    By tb_password =By.name("password");
    By btn_login  =By.name("login"); */

    // 3 Approach
    // page factory initialisation we define ABOVE Constructor

     @FindBy(name="user_name")
     private WebElement tb_username;

     //@FindBy(name="password")
     @FindBy(xpath="//input[@name='username']")
     private WebElement tb_password;

     @FindBy(name="login")
     private WebElement btn_login;

     @FindBy(xpath="//*[contains(text(),'you must specify a valid username and password.')]")
     private WebElement errorMsg;
     @FindBy(xpath="//img[@src='include/images/vtiger-crm.gif']")
     private WebElement logo;

    public void login(String uid, String pwd)// parameter pass
    {
        //driver.findElement(By.name("tb_username")).sendKeys("admin"); // 1 Approach
        //  driver.findElement(tb_username).sendKeys("admin"); // 2 Approach
        //driver.findElement(By.name("tb_password")).sendKeys("admin"); // 1 Approach
       // driver.findElement(By.name("login")).click();

        // 3 Approach
        //tb_username.sendKeys(uid);
        //tb_password.sendKeys(pwd);
        //btn_login.click();



        // Second logic
        SetUsername(uid);
        SetPassword(pwd);
        clickLogin();
    }
      // second logic steps
      public void SetUsername(String uid)
      {
          //tb_username.sendKeys(uid);
          CommomMethods.setText(tb_username, uid, "Username is set successfully");
      }
      public void SetPassword(String pwd)
      {
          //tb_password.sendKeys(pwd);
          CommomMethods.setText(tb_password, pwd, "Password is set successfully");
      }
      public void clickLogin()
      {
         // btn_login.click();
          CommomMethods.clickElement(btn_login,"login button clicked successfully ");
      }
       public void verifyUsername()
       {
           //tb_username.isDisplayed();
           CommomMethods.verifyElement(tb_username,"Username is verified successfully ");
       }

       public void verifyLogo()
       {
          // driver.findElement(By.xpath("//img[@src='include/image/vtiger-com.gif']")).isDisplayed();
           //logo.isDisplayed();
           CommomMethods.verifyElement(logo, "logo verified successfully");
       }

       public void verifyErrorMsg()
       {
           //errorMsg.isDisplayed();
           CommomMethods.verifyElement(errorMsg,"Error message verified successfully");
       }

    /*public void Invalidlogin() // no need to use valid and invalid because we use parameter
    {
        driver.findElement(By.name("tb_username")).sendKeys("admin1");
        driver.findElement(By.name("tb_password")).sendKeys("admin12");
        driver.findElement(By.name("login")).click();

        tb_username.sendKeys("admin1");
        tb_password.sendKeys("admin12");
        btn_login.click();
    }*/



}
