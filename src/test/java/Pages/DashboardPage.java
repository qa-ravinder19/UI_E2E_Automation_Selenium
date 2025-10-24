package Pages;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.ArrayList;
import java.util.List;

public class DashboardPage extends BaseClass {

    By totalCamerasCount = By.xpath("//p[text()='Total Cameras']//preceding::p[1]");
    By totalSitesCount = By.xpath("//p[text()='Total Sites']//preceding::p[1]");
    By totalOnlineCamera = By.xpath("//p[text()='Online Cameras']/preceding::p[1]");
    By totalOfflineCamera = By.xpath("//p[text()='Offline Cameras']/preceding::p[1]");
    By totalRecordingToCloudCamera = By.xpath("//p[text()='Cameras Recording To Cloud']/preceding::p[1]");

    public int getTotalCameraCountDashboard()
    {
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(totalCamerasCount)).getText();
        return Integer.parseInt(count);
    }

    public int getTotalSitesCountDashboard()
    {
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(totalSitesCount)).getText();
        return Integer.parseInt(count);
    }

    public int getTotalOnlineCameraDashboard()
    {
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(totalOnlineCamera)).getText();
        return Integer.parseInt(count);
    }

    public int getTotalOfflineCameraDashboard()
    {
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(totalOfflineCamera)).getText();
        return Integer.parseInt(count);
    }

    public int getRecordingToCloudCameraDashboard()
    {
        String count = wait.until(ExpectedConditions.visibilityOfElementLocated(totalRecordingToCloudCamera)).getText();
        return Integer.parseInt(count);
    }

    By alertTimeFromTable = By.xpath("//h4[text()='Recent Alerts']/following::table/tbody/tr/td[1]/div");

    public List<String> captureRecentAlerts()
    {
        List<String> list = new ArrayList<>();
        CommonMethods.wait(2000);
        List<WebElement> webElementList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(alertTimeFromTable));

        for(WebElement ele : webElementList) {
            String time = ele.getText();
            list.add(time);
        }
        return list;
    }
}