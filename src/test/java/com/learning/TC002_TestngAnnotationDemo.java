package com.learning;

import org.testng.annotations.*;

public class TC002_TestngAnnotationDemo {

    @BeforeClass
    public void login()
    {
        System.out.println("Log-in successful");
    }

    @AfterClass
    public void logout()
    {
        System.out.println("Log-out successful");
    }

    @Test(priority = 1)
    public void search()
    {
        System.out.println("Searching completed.");
    }

    @Test(priority = 2)
    public void advSearch()
    {
        System.out.println("Adv-search completed");
    }
}
