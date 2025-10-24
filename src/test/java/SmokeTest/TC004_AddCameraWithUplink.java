package SmokeTest;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Random;

interface CameraDetails {

    String camNameUplink = "cam_"+ CommonMethods.getTimestamp_hh_mm_ss();
    Random rand = new Random();
    String camSerialNumber = String.valueOf(rand.nextLong(10000000 , 99999999 + 1) + 10000000);
    String camMacAddress = "ASDFSADFAERWRSD";
    String camUsername = "root";
    String camPassword = "root";

}

public class TC004_AddCameraWithUplink extends BaseClass implements CameraDetails, SiteDetails, CustomerDetails{

    @Test(priority = 1, description = "Verify Add Camera by Created Customer")
    public void addCamera()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(customerEmail, "123456");
        pageFactory.getSidebarMenu().navigateToSitesPageFromSidemenu();
        pageFactory.getSidebarMenu().navigateToCamerasPageFromSideMenu();
        pageFactory.getCamerasPage().clickOnAddCameraButton();
        pageFactory.getCamerasPage().selectSiteForCamera(siteName+" Edit");
        pageFactory.getCamerasPage().selectTimeZone();
        pageFactory.getCamerasPage().enterCameraDetailsForUplink(camNameUplink, camSerialNumber, camMacAddress);
        pageFactory.getCamerasPage().enterCameraUsernameAndPassword(camUsername, camPassword);
        pageFactory.getCamerasPage().clickNextStepButton();
        String aknMsg = pageFactory.getDealerPage().acknowledgementMessage();
        pageFactory.getCamerasPage().selectPlanForCamera();
        if(aknMsg!=null) {
            Assert.assertTrue(aknMsg.contains("created"));
        }
    }

    @Test(priority = 2, description = "Verify Camera from Data Table")
    public void verifyCameraFromCameraList()
    {
        pageFactory.getCamerasPage().verifyCameraFromCameraTable(camNameUplink);
    }

    @Test(priority = 3, description = "Verify Edit Camera functionality")
    public void editCamera()
    {
        pageFactory.getCamerasPage().selectCameraForEditingFromCameraTable(camNameUplink);
        pageFactory.getCamerasPage().editCameraContent(" Edit");
        pageFactory.getCamerasPage().clickEditCameraButton();
        pageFactory.getCamerasPage().verifyCameraFromCameraTable(camNameUplink+" Edit");
    }

    @Test(priority = 4,description = "drag and drop camera")
    public void dragAndDrop()
    {
        pageFactory.getSidebarMenu().navigateToMonitoringPageFromSidemenu();
        pageFactory.getMonitorPage().switchToSitesTab();
        pageFactory.getMonitorPage().dragAndDropCamera(camNameUplink+" Edit");
    }
}