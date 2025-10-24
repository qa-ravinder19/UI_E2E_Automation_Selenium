package TestCases.Displays;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.testng.annotations.Test;

public class TC01_CreateAndVerifyDisplay extends BaseClass {

    @Test(priority = 1, description = "Create Display")
    public void createDisplay() {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail, Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToMonitoringPageFromSidemenu();
        pageFactory.getMonitorPage().switchToSitesTab();
        pageFactory.getMonitorPage().dragAndDropCamera(Properties.cameraForAlert);
        pageFactory.getMonitorPage().createDisplay("Test Display");
        CommonMethods.wait(1000);
    }

    @Test(priority = 2, description = "Verify Created Display from Displays Tab")
    public void verifyCreatedDisplay() {
        pageFactory.getMonitorPage().switchToDisplaysTab();
        CommonMethods.wait(1500);
        pageFactory.getMonitorPage().verifyDisplayFromDisplaysTab("Test Display");
        CommonMethods.wait(1500);
    }

    @Test(priority = 3, description = "Edit Created Display from Displays Tab")
    public void editCreatedDisplay() throws Exception {
        pageFactory.getMonitorPage().editDisplayFromDisplaysTab("Test Display", " Edit");
        Thread.sleep(1000);
        pageFactory.getMonitorPage().verifyDisplayFromDisplaysTab("Test Display Edit");
        Thread.sleep(1000);
    }

    @Test(priority = 4, description = "Delete Created Display from Displays Tab")
    public void deleteCreatedDisplay() throws Exception {
        pageFactory.getMonitorPage().deleteDisplayFromDisplaysTab("Test Display Edit");
        Thread.sleep(1000);

    }
}