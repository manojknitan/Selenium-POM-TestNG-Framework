package com.learning;


import org.testng.annotations.*;

public class TC001_AppTest
{
    @BeforeMethod
    public void setUp()
    {
        System.out.println("Set up initialized");
    }

    @Test(priority = 2)
    public void logIn()
    {
        System.out.println("user logged in");
    }

    @Test(priority = 4)
    public void testApp()
    {
        System.out.println("Testing is successful..from TC001.");
    }

    @Test(priority = 5)
    public void logOut()
    {
        System.out.println("Log out");
    }

    @AfterMethod
    public void tearDown()
    {
        System.out.println("completed");
    }

}

