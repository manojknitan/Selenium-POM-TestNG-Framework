package com.learning;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TC004_DependencyMethodsDemo
{
    @Test(priority = 1)
    public void openApp()
    {
        Assert.assertTrue(false);
        System.out.println("App opened successfully.");
    }

    @Test(priority = 2, dependsOnMethods = {"openApp"})
    public void logIn()
    {
        Assert.assertTrue(true);
        System.out.println("Log-in successful.");
    }

    @Test(priority = 3, dependsOnMethods = {"logIn"})
    public void logOut()
    {
        Assert.assertTrue(true);
        System.out.println("Log-out completed.");
    }

    @Test(priority = 4, dependsOnMethods = {"logIn"})
    public void search()
    {
        Assert.assertTrue(true);
        System.out.println("Searching");
    }

    @Test(priority = 5, dependsOnMethods = {"logIn"})
    public void advSearch()
    {
        Assert.assertTrue(true);
        System.out.println("Adv-search going on");
    }
}
