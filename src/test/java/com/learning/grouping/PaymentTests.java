package com.learning.grouping;

import org.testng.annotations.Test;

//sanity, regression(functional)
public class PaymentTests
{
    @Test(priority = 1, groups = {"sanity","regression","functional"})
    public void payInRupees()
    {
        System.out.println("In Rupees");
    }

    @Test(priority = 2, groups = {"sanity","regression","functional"})
    public void payInDollar()
    {
        System.out.println("In Dollar");
    }

    @Test(priority = 3, groups = {"sanity","regression","functional"})
    public void payInEuros()
    {
        System.out.println("In Euros");
    }

    @Test(priority = 4, groups = {"sanity","regression"})
    public void payInYen()
    {
        System.out.println("In Yen");
    }

}
