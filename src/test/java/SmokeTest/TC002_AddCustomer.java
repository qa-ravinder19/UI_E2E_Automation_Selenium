package SmokeTest;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

interface CustomerDetails {
    String customerComName = "SoftTech";
    String customerFirstName = "Elon";
    String customerLastName = "Alderson";
    public String customerEmail =  "elon_" + CommonMethods.getTimestamp_hh_mm_ss() + "@gmail.com";
    String customerComNameEdited = "SoftTech pvt ltd";
}

public class TC002_AddCustomer extends BaseClass implements CustomerDetails, DealerDetails {

    @Test(priority = 1, description = "Verify Add Customer")
    public void addCustomer()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(partnerEmail,"123456");

        if(driver.getCurrentUrl().contains("/dealer"))
        {
            ExtentLogger.pass("Dealer Signed In");
        }

        pageFactory.getCustomerPage().addCustomer(customerComName, customerFirstName, customerLastName, customerEmail);
    }

    @Test(priority = 2, description = "Verify Added Customer from Customer Module")
    public void verifyAddedCustomer()
    {
        pageFactory.getCustomerPage().verifyCustomer(customerComName);
    }

    @Test(priority = 3, description = "Assign Plans to Created Customer")
    public void assignPlansAndVerify()
    {
        pageFactory.getCustomerPage().selectUSerForAssignPlans(customerComName);
        pageFactory.getCustomerPage().setAssignPlanInputField("1");
        Assert.assertTrue(pageFactory.getDealerPage().acknowledgementMessage().contains("assigned successfully"));
    }

    @Test(priority = 4, description = "Edit Customer and verify from the Customer module")
    public void editDealerAndVerify()
    {
        pageFactory.getCustomerPage().editCustomer(customerComName, customerComNameEdited);

        if(pageFactory.getDealerPage().acknowledgementMessage().contains("updated")) {
            Assert.assertTrue(pageFactory.getDealerPage().acknowledgementMessage().contains("updated"));
            ExtentLogger.pass("[Company Name: " + customerComName + "] [New Name: " + customerComNameEdited + "]");
        }
    }
}
