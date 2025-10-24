package SmokeTest;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

interface DealerDetails {
    String dealerComName = "AllSafeTech";
    String partnerFirstName = "Elliot";
    String partnerLastName = "Test";
    public String partnerEmail =  "elliot_" + CommonMethods.getTimestamp_hh_mm_ss() + "@gmail.com";
    String dealerComNameEdited = "AllSafeTech pvt ltd";
}

public class TC001_AddDealer extends BaseClass implements DealerDetails {

    @Test(priority = 1, description = "Verify add dealer")
    public void addDealer()
    {
        pageFactory.getLoginPage().loginWithValidCredentials("admin@gmail.com","123456");
        if(driver.getCurrentUrl().contains("/owner"))
        {
            ExtentLogger.pass("Login with admin");
        }
        pageFactory.getDealerPage().addDealer(dealerComName, partnerFirstName, partnerLastName, partnerEmail);
    }

    @Test(priority = 2, description = "Verify added dealer from the Dealer module")
    public void verifyAddedDealer()
    {
        pageFactory.getDealerPage().verifyDealer(dealerComName);
    }

    @Test(priority = 3, description = "Assign Plan to Created Dealer")
    public void assignPlans()
    {
        pageFactory.getDealerPage().selectUSerForAssignPlans(dealerComName);
        pageFactory.getDealerPage().setAssignPlanInputField("1");
        if(pageFactory.getDealerPage().acknowledgementMessage()!=null) {
            Assert.assertTrue(pageFactory.getDealerPage().acknowledgementMessage().contains("assigned successfully"));
        }
    }

    @Test(priority = 4, description = "Edit dealer and verify from the Dealer module")
    public void editDealerAndVerify()
    {
        pageFactory.getDealerPage().editDealer(dealerComName, dealerComNameEdited);

        if(pageFactory.getDealerPage().acknowledgementMessage().contains("updated")) {
            if(pageFactory.getDealerPage().acknowledgementMessage()!=null) {
                Assert.assertTrue(pageFactory.getDealerPage().acknowledgementMessage().contains("updated"));
                ExtentLogger.pass("[Company Name: " + dealerComName + "] [New Name: " + dealerComNameEdited + "]");
            }
        }
    }
}