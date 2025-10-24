package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SidebarMenu extends BaseClass {
    By usersMenuOption = By.xpath("//div/span[text()='Users']");
    By settingsAlertMenuOption = By.xpath("(//div//span[text()='Alerts'])[2]");
    By rulesMenuOption = By.xpath("//div/span[text()='Rules']");
    By alertsMenuOption = By.xpath("(//div//span[text()='Alerts'])[1]");
    By settingsMenuOption = By.xpath("//div/span[text()='Settings']");
    By sitesMenuOption = By.xpath("//div/span[text()='Sites']");
    By monitoringMenuOption = By.xpath("//div/span[text()='Monitoring']");
    By cameraMenuOption = By.xpath("//div/span[text()='Cameras']");
    By archiveMenuOption = By.xpath("//div/span[text()='Archive']");
    By dashboardMenuOption = By.xpath("//span[text()='Dashboard']");

    public void navigateToUsersPageFromSidemenu() {
        wait.until(ExpectedConditions.elementToBeClickable(settingsMenuOption)).click();
        wait.until(ExpectedConditions.elementToBeClickable(usersMenuOption)).click();
        ExtentLogger.pass("Navigated to users page from sidemenu");
    }

    public void navigateToRulesPageFromSidemenu() {
        wait.until(ExpectedConditions.elementToBeClickable(settingsMenuOption)).click();
        wait.until(ExpectedConditions.elementToBeClickable(settingsAlertMenuOption)).click();
        wait.until(ExpectedConditions.elementToBeClickable(rulesMenuOption)).click();
        ExtentLogger.pass("Navigated to rules page from sidemenu");
    }

    public void navigateToAlertsPageFromSidemenu() {
        wait.until(ExpectedConditions.elementToBeClickable(alertsMenuOption)).click();
        ExtentLogger.pass("Navigated to alerts page from sidemenu");
    }

    public void  navigateToSitesPageFromSidemenu(){
        wait.until(ExpectedConditions.elementToBeClickable(settingsMenuOption)).click();
        wait.until(ExpectedConditions.elementToBeClickable(sitesMenuOption)).click();
        ExtentLogger.pass("Navigated to sites page from sidemenu");
    }

    public void navigateToMonitoringPageFromSidemenu() {
        wait.until(ExpectedConditions.elementToBeClickable(monitoringMenuOption)).click();
        ExtentLogger.pass("Navigated to Monitoring page from sidemenu");
    }

    public void navigateToDashboardPageFromSidemenu() {
        wait.until(ExpectedConditions.elementToBeClickable(dashboardMenuOption)).click();
        ExtentLogger.pass("Navigated to Dashboard page from sidemenu");
    }

    public void navigateToCamerasPageFromSideMenu()
    {
        wait.until(ExpectedConditions.elementToBeClickable(cameraMenuOption)).click();
        ExtentLogger.pass("Navigated to Cameras page from sidemenu");
    }

    public void navigateToArchivePageFromSideManu()
    {
        wait.until(ExpectedConditions.elementToBeClickable(archiveMenuOption)).click();
        CommonMethods.wait(1500);
        ExtentLogger.pass("Navigated to Archive page from sidemenu");
    }
}