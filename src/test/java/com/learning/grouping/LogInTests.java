package com.learning.grouping;

import org.testng.annotations.Test;


//sanity
public class LogInTests
{
    @Test(groups = {"sanity"})
    private void loginByFacebook()
    {
        System.out.println("Facebook");
    }

    @Test(groups = {"sanity"})
    private void loginByGoogle()
    {
        System.out.println("Google");
    }

    @Test(groups = {"sanity"})
    private void loginByTwitter()
    {
        System.out.println("Twitter");
    }

    @Test(groups = {"sanity"})
    private void loginByGmail()
    {
        System.out.println("Gmail");
    }
}
