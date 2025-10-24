package TestCases.Dashboard;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TC001_VerifyDashboard extends BaseClass {

    int totalSites = 0;
    int totalCameras = 0;
    int totalOnlineCameras = 0;
    int totalOfflineCameras = 0;
    int totalRecordingYesCameras = 0;
    int totalCamerasDashboard = 0;
    int totalOnlineCamerasDashboard = 0;
    int totalOfflineCamerasDashboard = 0;
    int totalRecordingYesCamerasDashboard = 0;
    int totalSitesDashboard = 0;
    List<String> alertsFromAlertPage;

    @Test(priority = 1, description = "Capture Cameras and Site count from Camera Page and Site")
    public void dataFromCameraAndSitePage() {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail, Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToSitesPageFromSidemenu();
        totalSites = pageFactory.getSitesPage().getSitesCount();
        ExtentLogger.pass("Total Sites: "+totalSites);
        pageFactory.getSidebarMenu().navigateToCamerasPageFromSideMenu();
        totalCameras = pageFactory.getCamerasPage().getTotalCameras();
        CommonMethods.wait(2000);
        ExtentLogger.pass("Total Cameras: " + totalCameras);
        driver.navigate().refresh();
        CommonMethods.wait(2000);
        totalOnlineCameras = pageFactory.getCamerasPage().getOnlineCameras();
        CommonMethods.wait(2000);
        ExtentLogger.pass("Online Cameras: "+totalOnlineCameras);
        driver.navigate().refresh();
        CommonMethods.wait(2000);
        totalOfflineCameras = pageFactory.getCamerasPage().getOfflineCameras();
        CommonMethods.wait(2000);
        ExtentLogger.pass("Offline Cameras: "+totalOfflineCameras);
        driver.navigate().refresh();
        CommonMethods.wait(2000);
        totalRecordingYesCameras = pageFactory.getCamerasPage().getCameraWithRecording();
        ExtentLogger.pass("Cloud Recording Cameras: "+totalRecordingYesCameras);

    }

    @Test(priority = 2, description = "Verify Cameras and Site and Cameras count from Dashboard")
    public void verifyDataFromDashboard() {
        pageFactory.getSidebarMenu().navigateToDashboardPageFromSidemenu();
        CommonMethods.wait(3000);
        totalCamerasDashboard = pageFactory.getDashboardPage().getTotalCameraCountDashboard();
        totalOnlineCamerasDashboard = pageFactory.getDashboardPage().getTotalOnlineCameraDashboard();
        totalOfflineCamerasDashboard = pageFactory.getDashboardPage().getTotalOfflineCameraDashboard();
        totalRecordingYesCamerasDashboard = pageFactory.getDashboardPage().getRecordingToCloudCameraDashboard();
        totalSitesDashboard = pageFactory.getDashboardPage().getTotalSitesCountDashboard();

        if (totalCamerasDashboard == totalCameras) {
            ExtentLogger.pass("Total Camera = CameraPage > [" + totalCameras + "] DashboardPage > [" + totalCamerasDashboard + "]");
        } else {
            ExtentLogger.fail("Total Camera = CameraPage > [" + totalCameras + "] DashboardPage > [" + totalCamerasDashboard + "]");
        }

        if (totalOnlineCamerasDashboard == totalOnlineCameras) {
            ExtentLogger.pass("Online Camera = CameraPage > [" + totalOnlineCameras + "] DashboardPage > [" + totalOnlineCamerasDashboard + "]");
        } else {
            ExtentLogger.fail("Online Camera = CameraPage > [" + totalOnlineCameras + "] DashboardPage > [" + totalOnlineCamerasDashboard + "]");
        }

        if (totalOfflineCamerasDashboard == totalOfflineCameras) {
            ExtentLogger.pass("Offline Camera = CameraPage > [" + totalOfflineCameras + "] DashboardPage > [" + totalOfflineCamerasDashboard + "]");
        } else {
            ExtentLogger.fail("Offline Camera = CameraPage > [" + totalOfflineCameras + "]  DashboardPage > [" + totalOfflineCamerasDashboard + "]");
        }

        if (totalRecordingYesCamerasDashboard == totalRecordingYesCameras) {
            ExtentLogger.pass("Cloud Recording Camera = CameraPage > [" + totalRecordingYesCameras + "]  DashboardPage > [" + totalRecordingYesCamerasDashboard + "]");
        } else {
            ExtentLogger.fail("Cloud Recording Camera = CameraPage > [" + totalRecordingYesCameras + "]  DashboardPage > [" + totalRecordingYesCamerasDashboard + "]");
        }

        if (totalSites == totalSitesDashboard) {
            ExtentLogger.pass("Total sites = SitePage > [" + totalSites + "]  DashboardPage > [" + totalSitesDashboard + "]");
        } else {
            ExtentLogger.fail("Total sites = SitePage > [" + totalSites + "]  DashboardPage > [" + totalSitesDashboard + "]");
        }
    }

    @Test(priority = 3, description = "Capture 5 Recent Alerts from Alert Table")
    public void captureRecentAlerts() {
        pageFactory.getSidebarMenu().navigateToAlertsPageFromSidemenu();
        alertsFromAlertPage = pageFactory.getAlertsPage().capture5RecentAlerts();
        for (String alertTime : alertsFromAlertPage) {
            ExtentLogger.pass(alertTime);
        }
    }

    @Test(priority = 4, description = "Verify 5 Recent Alerts from Dashboard Page")
    public void verifyRecentAlerts() {
        pageFactory.getSidebarMenu().navigateToDashboardPageFromSidemenu();
        for (String alertTime : pageFactory.getDashboardPage().captureRecentAlerts()) {
            ExtentLogger.pass(alertTime);
        }
        Assert.assertTrue(alertsFromAlertPage.equals(pageFactory.getDashboardPage().captureRecentAlerts()));
        CommonMethods.wait(2000);
    }
}
