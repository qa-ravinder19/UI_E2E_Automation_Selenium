package TestCases.SitesModule;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;


public class TC01_CreateSiteAndVerifyFromMonitoring extends BaseClass{

    String siteName = "A_Test_Site"+ CommonMethods.getTimestamp_hh_mm_ss();
    String subSiteName = "Sub_Test_Site"+ CommonMethods.getTimestamp_hh_mm_ss();
    String address = "2512 Nicholas St, Omaha, NE 68132";

    @Test(priority = 1,description = "Create a Site")
    public void addSite()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail, Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToSitesPageFromSidemenu();
        pageFactory.getSitesPage().clickAddSite();
        pageFactory.getSitesPage().addSite_V2(siteName);
        pageFactory.getSitesPage().ClickAndAddAddress(address);
        pageFactory.getSitesPage().createSite();
    }

    @Test(priority = 2,description = "Verify the created site from Monitoring page")
    public void verifyFromMonitoringPage()
    {
        pageFactory.getSidebarMenu().navigateToMonitoringPageFromSidemenu();
        pageFactory.getMonitorPage().switchToSitesTab();
        pageFactory.getMonitorPage().verifySiteFromMonitoring(siteName,subSiteName);
    }

    @Test(priority = 3,description = "Delete the created site")
    public void deleteSite()
    {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/span[text()='Sites']"))).click();
        ExtentLogger.pass("Navigated to sites page from sidemenu");
        pageFactory.getSitesPage().searchSite(siteName);
        pageFactory.getSitesPage().hoverSiteAndDelete_V2(siteName);
        pageFactory.getSitesPage().confirmDeletion();
        CommonMethods.wait(2500);
    }
}
