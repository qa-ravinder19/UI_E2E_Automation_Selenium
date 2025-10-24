package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ArchivePage extends BaseClass {

    By clipTitle = By.xpath("//a[contains(@href,'/customer/archive')]/span[2]/span");
    By deleteOnPopup = By.xpath("//button[text()='Delete']");
    By _12HoursToggle = By.xpath("//div[text()='12 hour']/button");
    By generatedLink = By.xpath("//div[text()='12 hour']/button/following::textarea");
    By copyLinkButton = By.xpath("//button[text()='Copy link']");

    public void verifyCreateClipFromArchive(String title)
    {
        try
        {
            CommonMethods.wait(2000);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class='group relative']//span[text()='video is being processed']")));
            VerifyRecentClip(title);
        }
        catch(Exception e)
        {
            driver.navigate().refresh();
            ExtentLogger.pass("Driver refreshed the page");
            VerifyRecentClip(title);
        }
    }

    private void VerifyRecentClip(String title) {
        boolean status = false;
        CommonMethods.wait(1500);
        List<WebElement> myList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(clipTitle));

        for (WebElement webElement : myList) {
            if (webElement.getText().equals(title)) {
                ExtentLogger.pass(title + " is reflecting on the Archive Page.");
                CommonMethods.wait(1000);
                status = true;
                break;
            }
        }
        if(!status)
        {
            ExtentLogger.fail(title + " is not reflecting on the Archive Page.");
        }
    }

    public void sharedCreatedClip(String title)
    {
        boolean status = false;
        By shareButton = By.xpath("//span[text()='"+title+"']/preceding::span[1]/button[1]");
        CommonMethods.wait(1500);
        List<WebElement> myList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(clipTitle));

        for (WebElement webElement : myList) {
            if (webElement.getText().equals(title)) {
                ExtentLogger.pass(title + " is reflecting on the Archive Page.");
                action.moveToElement(webElement).perform();
                wait.until(ExpectedConditions.elementToBeClickable(shareButton)).click();
                ExtentLogger.pass("Clicked Share Button");
                wait.until(ExpectedConditions.elementToBeClickable(_12HoursToggle)).click();
                ExtentLogger.pass("Enable 12Hours toggle button");
                String generated_link = wait.until(ExpectedConditions.elementToBeClickable(generatedLink)).getText();
                CommonMethods.wait(1000);
                ExtentLogger.pass("Shareable link: "+generated_link);
                wait.until(ExpectedConditions.elementToBeClickable(copyLinkButton)).click();
                ExtentLogger.pass("Clicked Copy Link Button");
                CommonMethods.wait(1000);
                status = true;
                break;
            }
        }
        if(!status)
        {
            ExtentLogger.fail(title + " is not reflecting on the Archive Page.");
        }
    }

    public void deleteCreatedClip(String title)
    {
        boolean status = false;
        By deleteButton = By.xpath("//span[text()='"+title+"']/preceding::span[1]/button[3]");
        CommonMethods.wait(1500);
        List<WebElement> myList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(clipTitle));

        for (WebElement webElement : myList) {
            if (webElement.getText().equals(title)) {
                ExtentLogger.pass(title + " is reflecting on the Archive Page.");
                action.moveToElement(webElement).perform();
                System.out.println(webElement.getText());
                wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
                ExtentLogger.pass("Hover and Clicked Delete Button");
                wait.until(ExpectedConditions.elementToBeClickable(deleteOnPopup)).click();
                ExtentLogger.pass("Confirm Delete");
                CommonMethods.wait(1500);
                status = true;
                break;
            }
        }
        if(!status)
        {
            ExtentLogger.fail(title + " is not reflecting on the Archive Page.");
        }
    }
}
