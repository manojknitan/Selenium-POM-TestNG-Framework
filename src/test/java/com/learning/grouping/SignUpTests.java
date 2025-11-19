package com.learning.grouping;

import org.testng.annotations.Test;


//regression
public class SignUpTests
{
    @Test(priority = 1, groups = {"regression"})
    private void signupByFacebook()
    {
        System.out.println("Facebook");
    }

    @Test(priority = 2, groups = {"regression"})
    private void signupByGoogle()
    {
        System.out.println("Google");
    }

    @Test(priority = 3, groups = {"regression"})
    private void signupByGmail()
    {
        System.out.println("Gmail");
    }

    @Test(priority = 4, groups = {"regression"})
    private void signupByTwitter()
    {
        System.out.println("Twitter");
    }
}
