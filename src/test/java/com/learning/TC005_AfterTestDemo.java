package com.learning;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class TC005_AfterTestDemo {

    @Test
    public void testABC()
    {
        System.out.println("@After-test testing successful.");
    }

    @AfterTest
    public void logout()
    {
        System.out.println("@After-Test Log-out successful");
    }
}
