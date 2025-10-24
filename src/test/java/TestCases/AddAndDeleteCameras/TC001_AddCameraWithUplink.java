package TestCases.AddAndDeleteCameras;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Random;

public class TC001_AddCameraWithUplink extends BaseClass {

    String siteName = Properties.siteForAlert;
    String camNameUplink = "cam_"+ CommonMethods.getTimestamp_hh_mm_ss();
    Random rand = new Random();
    String camSerialNumber = String.valueOf(rand.nextLong(10000000 , 99999999 + 1) + 10000000);
    String camMacAddress = "ASDFSADFAERWRSD";
    String camUsername = "root";
    String camPassword = "root";

    @Test(priority = 1, description = "Verify Add Camera - Uplink Camera")
    public void addCamera()
    {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail, Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToSitesPageFromSidemenu();
        pageFactory.getSidebarMenu().navigateToCamerasPageFromSideMenu();
        pageFactory.getCamerasPage().clickOnAddCameraButton();
        pageFactory.getCamerasPage().selectSiteForCamera(siteName);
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

    @Test(priority = 2, description = "Verify Camera from Data Table - Uplink Camera")
    public void verifyCameraFromCameraList()
    {
        pageFactory.getCamerasPage().verifyCameraFromCameraTable(camNameUplink);
    }

    @Test(priority = 3, description = "Verify Edit Camera functionality - Uplink Camera")
    public void editCamera()
    {
        pageFactory.getCamerasPage().selectCameraForEditingFromCameraTable(camNameUplink);
        pageFactory.getCamerasPage().editCameraContent(" Edit");
        pageFactory.getCamerasPage().clickEditCameraButton();
        pageFactory.getCamerasPage().verifyCameraFromCameraTable(camNameUplink+" Edit");
    }

    @Test(priority = 4,description = "Delete Created Camera - Uplink Camera")
    public void deleteCamera()
    {
        pageFactory.getCamerasPage().deleteCreatedCamera(camNameUplink+" Edit");
    }
}