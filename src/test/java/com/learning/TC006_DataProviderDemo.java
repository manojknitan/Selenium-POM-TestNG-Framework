package com.learning;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TC006_DataProviderDemo
{
    @BeforeClass
    public void setUp()
    {
        System.out.println("Initializing Setup");
    }

    @Test(dataProvider = "prop")
    public void testLogIn(String fname, String lname, String value)
    {
        System.out.println("-------------------------------------------------");
        System.out.println("Hi "+fname+","+lname+"!!!");
        System.out.println("Log-in successful and your value is: "+value);
        System.out.println("-------------------------------------------------");
    }

    @AfterClass
    public void tearDown()
    {
        System.out.println("Completed");
    }

    @DataProvider(name = "prop", indices = {0,2,3})
    public Object[][] logInData()
    {
        Object [][] data = {
                {"Manoj", "Kumar","p1"},
                {"Abhishek","Kumar","p2"},
                {"Anamika","Devi","p3"},
                {"Anuradha","Devi","p4"}
        };
        return data;
    }
}
