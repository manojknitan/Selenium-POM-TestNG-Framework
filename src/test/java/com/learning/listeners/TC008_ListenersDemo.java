package com.learning.listeners;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.learning.listeners.MyListeners.class)
public class TC008_ListenersDemo {

        @BeforeClass
        void setUp()
        {
            System.out.println("Initializing");
        }

        @Test
        void testLogo()
        {
            System.out.println("Logo is available");
        }

        @Test
        void testTitle()
        {
            Assert.fail("Test has been failed.");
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


