package com.learning.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    //variables
    WebDriver driver;

    //constructor
    LoginPage(WebDriver driver)
    {
        this.driver = driver;
    }

    //locators
    By txt_username_loc = By.xpath("//input[@placeholder='Username']");
    By txt_password_loc = By.xpath("//input[@placeholder='Password']");
    By btn_login_loc = By.xpath("//button[@type='submit']");

    //action methods
    public void setUserName(String uname)
    {
        driver.findElement(txt_username_loc).sendKeys(uname);
    }

    public void setPassword(String pwd)
    {
        driver.findElement(txt_password_loc).sendKeys(pwd);
    }

    public void clickLogin()
    {
        driver.findElement(btn_login_loc).click();
    }
}
