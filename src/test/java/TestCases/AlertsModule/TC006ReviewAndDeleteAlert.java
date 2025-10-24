package TestCases.AlertsModule;

import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.testng.annotations.Test;

public class TC006ReviewAndDeleteAlert extends BaseClass {

    String alertTime = null;

    @Test(priority = 1, description = "Verify alert Status as Review")
    public void verifyAlertStatusAsReview()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail,Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToAlertsPageFromSidemenu();
        alertTime = pageFactory.getAlertsPage().getAlertTimeAndStatus();
    }

    @Test(priority = 2, description = "Verify alert status as Processing when user Click On Review Button")
    public void verifyAlertStatusProcessing()
    {
        pageFactory.getAlertsPage().verifyStatusAsProcessing(alertTime);
    }

    @Test(priority = 3, description = "Verify alert status as Processed when user Click on Done Button")
    public void verifyAlertStatusProcessed()
    {
        pageFactory.getAlertsPage().verifyStatusAsProcessed(alertTime);
    }

    @Test(priority = 4, description = "Verify Preview Button functionality")
    public void verifyPreviewScreen()
    {
        pageFactory.getAlertsPage().verifyPreviewScreen(alertTime);
    }
}