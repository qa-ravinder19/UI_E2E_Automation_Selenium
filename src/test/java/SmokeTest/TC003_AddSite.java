package SmokeTest;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

interface SiteDetails {
    String siteName = "A_Test_Site"+ CommonMethods.getTimestamp_hh_mm_ss();
    String address = "2512 Nicholas St, Omaha, NE 68132";
}

public class TC003_AddSite extends BaseClass implements SiteDetails, CustomerDetails {

        @Test(priority = 1,description = "Create a Site")
        public void addSite() throws Exception
        {
            pageFactory.getLoginPage().loginWithValidCredentials(customerEmail, "123456");
            pageFactory.getSidebarMenu().navigateToSitesPageFromSidemenu();
            pageFactory.getSitesPage().clickAddSite();
            pageFactory.getSitesPage().addSite_V2(siteName);
            pageFactory.getSitesPage().ClickAndAddAddress(address);
            pageFactory.getSitesPage().createSite();
            String acknowMsg = pageFactory.getDealerPage().acknowledgementMessage();
            Assert.assertTrue((acknowMsg.contains("created")) && (acknowMsg!=null));
        }

        @Test(priority = 2,description = "Verify the created site from Monitoring page")
        public void verifySiteFromMonitoringPage()
        {
            pageFactory.getSidebarMenu().navigateToMonitoringPageFromSidemenu();
            pageFactory.getMonitorPage().switchToSitesTab();
            pageFactory.getMonitorPage().verifySiteFromMonitoring(siteName,null);
        }

    @Test(priority = 3,description = " Edit and Verify Site")
    public void editAndVerifySite()
    {
        pageFactory.getSidebarMenu().navigateToSitesPageFromSidemenu();
        pageFactory.getSitesPage().searchSite(siteName);
        pageFactory.getSitesPage().hoverAndEditCreatedSite(siteName," Edit");
        driver.navigate().refresh();
        pageFactory.getSitesPage().searchSite(siteName+" Edit");
        String getSiteNameAfterEdit = pageFactory.getSitesPage().verifyContent(siteName+" Edit");
        ExtentLogger.pass("[Site Neme: "+siteName+" ][New Name: "+getSiteNameAfterEdit+"]");
        Assert.assertEquals(getSiteNameAfterEdit, siteName+" Edit");
    }
}
