package com.vtiger.utils;

import io.cucumber.java.an.E;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommomMethods {
    private WebDriver driver;
    private static WebDriverWait wait;

    private CommomMethods(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public static void setText(WebElement elm, String value, String msg)
    {  try{
        wait.until(ExpectedConditions.visibilityOf(elm));
        elm.clear();
        elm.sendKeys(value);
        System.out.println("msg");
    }catch (Exception e)
    {
        System.out.println("Failed to set text due to error "+e.getMessage());
        //capture screenshot
    }
    }

    public static void clickElement(WebElement elm, String msg)
    {  try
    {
        wait.until(ExpectedConditions.visibilityOf(elm));
        elm.click();
        System.out.println("msg");
    }catch (Exception e)
    {
        System.out.println("Failed to click element due to error "+e.getMessage());
        //capture screenshot
    }
}

    public static void verifyElement(WebElement elm, String msg) {
        try {
            wait.until(ExpectedConditions.visibilityOf(elm));
            elm.isDisplayed();
            System.out.println("msg");
        } catch (Exception e) {
            System.out.println("Failed to set text due to error " + e.getMessage());
            //capture screenshot
        }
    }}