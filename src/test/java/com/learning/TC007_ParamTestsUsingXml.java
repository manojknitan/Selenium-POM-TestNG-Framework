package com.learning;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.Objects;

public class TC007_ParamTestsUsingXml
{
    @BeforeClass
    @Parameters({"browser","weight"})
    void setUp(String br, String w)
    {
        System.out.println("Initializing");

        if(br.equals("chrome"))
            System.out.println("Launching Chrome and weight is: --> "+w);
        else if(br.equals("firefox"))
            System.out.println("Launching firefox and weight is: --> "+w);
        else
            System.out.println("Launching Edge and weight is: --> "+w);

    }

    @Test
    void testLogo()
    {
        System.out.println("Logo is available");
    }

    @Test
    void testTitle()
    {
        System.out.println("Title is available");
    }

    @Test
    void testLogIn()
    {
        System.out.println("Log-in is successful");
    }

    @AfterClass
    void tearDown()
    {
        System.out.println("completed");
    }
}
