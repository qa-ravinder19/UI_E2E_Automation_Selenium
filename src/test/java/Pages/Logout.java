package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Logout extends BaseClass {

    By customer = By.xpath("//span[text()='Settings']/following::div[1]/button/span");
    By dealerAndAdmin = By.xpath("//button/div");
    By signOut = By.xpath("//div[@dir='ltr']/div/div/*[local-name()='svg']");

    public void logoutCustomer()
    {
        driver.navigate().refresh();
        CommonMethods.wait(3000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(customer)).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(signOut)).click();
        ExtentLogger.pass("Customer Logged Out");
    }

    public void logoutDealerOrAdmin()
    {
        CommonMethods.wait(2000);
        wait.until(ExpectedConditions.elementToBeClickable(dealerAndAdmin)).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(signOut)).click();
        ExtentLogger.pass("Admin/Dealer Logged Out");
    }
}
