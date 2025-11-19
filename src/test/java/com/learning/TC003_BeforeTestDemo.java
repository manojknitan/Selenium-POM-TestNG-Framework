package com.learning;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC003_BeforeTestDemo {

    @Test
    public void testXYZ()
    {
        System.out.println("@Before-test testing successful.");
    }

    @BeforeTest
    public void login()
    {
        System.out.println("@Before-Test Log-in successful");
    }
}
