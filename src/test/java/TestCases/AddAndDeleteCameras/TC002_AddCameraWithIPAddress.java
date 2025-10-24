package TestCases.AddAndDeleteCameras;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC002_AddCameraWithIPAddress extends BaseClass {

    String siteName = Properties.siteForAlert;
    String camNameIP = "cam_IP_"+ CommonMethods.getTimestamp_hh_mm_ss();
    String ipAddress = "192.168.12.45";
    String httpPort = "8080";
    String RTSPPort = "3308";
    String camUsername = "root";
    String camPassword = "root";

    @Test(priority = 1, description = "Verify Add Camera - IP Address")
    public void addCamera()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail, Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToSitesPageFromSidemenu();
        pageFactory.getSidebarMenu().navigateToCamerasPageFromSideMenu();
        pageFactory.getCamerasPage().clickOnAddCameraButton();
        pageFactory.getCamerasPage().selectCameraWithIP();
        pageFactory.getCamerasPage().selectSiteForCamera(siteName);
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

    @Test(priority = 2, description = "Verify Camera from Data Table - IP Camera")
    public void verifyCameraFromCameraList()
    {
        pageFactory.getCamerasPage().verifyCameraFromCameraTable(camNameIP);
    }

    @Test(priority = 3, description = "Verify Edit Camera functionality - IP Camera")
    public void editCamera()
    {
        pageFactory.getCamerasPage().selectCameraForEditingFromCameraTable(camNameIP);
        pageFactory.getCamerasPage().editCameraContent(" Edit");
        pageFactory.getCamerasPage().clickEditCameraButton();
        pageFactory.getCamerasPage().verifyCameraFromCameraTable(camNameIP+" Edit");
    }

    @Test(priority = 4,description = "Delete Created Camera - IP Camera")
    public void deleteCamera()
    {
        pageFactory.getCamerasPage().deleteCreatedCamera(camNameIP+" Edit");
    }
}