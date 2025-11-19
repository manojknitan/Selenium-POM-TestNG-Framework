package com.learning.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class LoginPageFactory {
    //variables
    WebDriver driver;

    //constructor
    LoginPageFactory(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    //locators
    //@FindBy(xpath = "//input[@placeholder='Username']")
    @FindBy(how= How.XPATH, using = "//input[@placeholder='Username']")
    WebElement txt_username;

    //@FindBy(xpath = "//input[@placeholder='Password']")
    @FindBy(how=How.XPATH, using = "//input[@placeholder='Password']")
    WebElement txt_password;

    //@FindBy(xpath = "//button[@type='submit']")
    @FindBy(how = How.XPATH, using = "//button[@type='submit']")
    WebElement btn_login;

    @FindBy(tagName = "a")
    List<WebElement> links;

    //action methods
    public void setUserName(String uname)
    {
        txt_username.sendKeys(uname);
    }

    public void setPassword(String pwd)
    {
        txt_password.sendKeys(pwd);
    }

    public void clickLogin()
    {
        btn_login.click();
    }
}
