package SmokeTest;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC004_AddCameraWithIPAddress extends BaseClass implements CameraDetails, SiteDetails, CustomerDetails{

    String customerEmail1 = "customerdev@gmail.com";
    String siteName1 = "Supreme Office";
    String camNameIP = "C002 IP";
    String ipAddress = "192.168.12.45";
    String httpPort = "8080";
    String RTSPPort = "3308";

    @Test(priority = 1, description = "Verify Add Camera by Created Customer")
    public void addCamera()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(customerEmail1, "123456");
        pageFactory.getSidebarMenu().navigateToSitesPageFromSidemenu();
        pageFactory.getSidebarMenu().navigateToCamerasPageFromSideMenu();
        pageFactory.getCamerasPage().clickOnAddCameraButton();
        pageFactory.getCamerasPage().selectCameraWithIP();
        pageFactory.getCamerasPage().selectSiteForCamera(siteName1);
        pageFactory.getCamerasPage().selectTimeZone();
        pageFactory.getCamerasPage().enterCameraDetailsForIPCam(camNameIP, ipAddress, httpPort, RTSPPort);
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
        pageFactory.getCamerasPage().verifyCameraFromCameraTable(camNameIP);
    }

    @Test(priority = 3, description = "Verify Edit Camera functionality", enabled = false)
    public void editCamera()
    {
        pageFactory.getCamerasPage().selectCameraForEditingFromCameraTable(camNameIP);
        pageFactory.getCamerasPage().editCameraContent(" Edit");
        pageFactory.getCamerasPage().clickEditCameraButton();
        pageFactory.getCamerasPage().verifyCameraFromCameraTable(camNameIP+" Edit");
        CommonMethods.wait(10000);
    }

    @Test(priority = 4,description = "drag and drop camera")
    public void dragAndDrop()
    {
        pageFactory.getSidebarMenu().navigateToMonitoringPageFromSidemenu();
        pageFactory.getMonitorPage().switchToSitesTab();
        pageFactory.getMonitorPage().dragAndDropCamera(camNameIP+" Edit");
    }
}