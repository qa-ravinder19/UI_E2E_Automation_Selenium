package SmokeTest;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC006_DeleteCreatedData extends BaseClass implements SiteDetails, CameraDetails, CustomerDetails {

    @Test(priority = 1, description = "Delete Created Camera and Site with Customer Account")
    public void deleteCreatedCameraAndSiteByCustomer()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(customerEmail,"123456");
        pageFactory.getSidebarMenu().navigateToSitesPageFromSidemenu();
        pageFactory.getSitesPage().searchSite(siteName+" Edit");
        pageFactory.getSitesPage().hoverSiteAndDelete_V2(siteName+" Edit");
        pageFactory.getSitesPage().confirmDeletion();
        CommonMethods.wait(2500);
        pageFactory.getSidebarMenu().navigateToCamerasPageFromSideMenu();
        pageFactory.getCamerasPage().deleteCreatedCamera(camNameUplink+" Edit");
        pageFactory.logout().logoutCustomer();
    }
}