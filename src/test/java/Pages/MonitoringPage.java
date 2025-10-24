package Pages;
import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class MonitoringPage extends BaseClass {

    By Sites = By.xpath("//button[text()='Sites']");
    By cameraAndSitesListUnderSites = By.xpath("//button[text()='Sites']//following::p");
    By player = By.xpath("//div[contains(@class, 'players')]");
    By createDisplay = By.xpath("//button[text()='Create Display']");
    By displayNameField = By.xpath("//input[@name='name']");
    By displayStatusDropDown = By.xpath("//div[text()='Private']");
    By displayStatusAsPublic = By.xpath("//li[text()='Public']");
    By submitButton = By.xpath("//button[@type='submit']");

    By displayTab = By.xpath("//button[text()='Displays']");
    By displayNameList = By.xpath("//button[text()='Displays']//following::p");

    By livePreviewDropdown = By.xpath("//div[text()='Live Preview']");
    By recordings = By.xpath("//li[text()='Records & Controls']");
    By createClip = By.xpath("//button[text()='Create Display']/following::div[2]/button[2]");
    By clipTitleField = By.xpath("//input[@id='clipTitle']");
    By createClipButton = By.xpath("//form/div/div[2]/button[text()='Create Clip']");
    By beforeIncident = By.xpath("//input[@id='beforeIncident']");
    By afterIncident = By.xpath("//input[@id='afterIncident']");

    public void switchToSitesTab()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Sites));
        wait.until(ExpectedConditions.elementToBeClickable(Sites)).click();
        CommonMethods.wait(2000);
    }

    public void verifySiteFromMonitoring(String site,String subSite)
    {
        boolean status = false;
        //Catch all web elements into list
        List<WebElement> myList = driver.findElements(cameraAndSitesListUnderSites);

        for (WebElement webElement : myList) {
            if (webElement.getText().equals(site)) {
                ExtentLogger.pass(webElement.getText() + " is reflecting on the Monitoring page.");
                status = true;
                break;
            }
        }
        if(!status)
        {
            ExtentLogger.fail(site + " is not reflecting on the Monitoring page.");
        }
        CommonMethods.wait(3000);
    }

    public void dragAndDropCamera(String camName)
    {
        boolean status = false;

        List<WebElement> myList=driver.findElements(cameraAndSitesListUnderSites);

        for (WebElement webElement : myList) {
            if (webElement.getText().equals(camName)) {
                action.dragAndDrop(webElement,wait.until(ExpectedConditions.visibilityOfElementLocated(player))).perform();
                status = true;
                break;
            }
        }
        if(!status)
        {
            ExtentLogger.fail(camName + " is not reflecting on the Monitoring page.");
        }
    }

    public void createDisplay(String displayName)
    {
        wait.until(ExpectedConditions.elementToBeClickable(createDisplay)).click();
        ExtentLogger.pass("Clicked Create Display button");
        wait.until(ExpectedConditions.visibilityOfElementLocated(displayNameField)).sendKeys(displayName);
        ExtentLogger.pass("Entered display name: "+displayName);
        wait.until(ExpectedConditions.elementToBeClickable(displayStatusDropDown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(displayStatusAsPublic)).click();
        ExtentLogger.pass("Select Display status: Public");
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
        ExtentLogger.pass("Clicked Submit button");
    }

    public void switchToDisplaysTab()
    {
        wait.until(ExpectedConditions.elementToBeClickable(displayTab)).click();
    }

    public void verifyDisplayFromDisplaysTab(String displayName)
    {
        boolean status = false;
        CommonMethods.wait(1500);
        List<WebElement> myList = driver.findElements(displayNameList);

        for (WebElement webElement : myList) {
            if (webElement.getText().equals(displayName)) {
                ExtentLogger.pass(displayName + " is reflecting on the Display tab.");
                status = true;
                break;
            }
        }
        if(!status)
        {
            ExtentLogger.fail(displayName + " is not reflecting on the Display tab.");
        }
    }

    public void editDisplayFromDisplaysTab(String displayName, String editedName)
    {
        boolean status = false;
        CommonMethods.wait(1500);
        List<WebElement> myList = driver.findElements(displayNameList);

        for (WebElement webElement : myList) {
            if (webElement.getText().equals(displayName)) {
                ExtentLogger.pass(displayName + " is reflecting on the Display tab.");
                action.moveToElement(webElement).perform();
                CommonMethods.wait(1000);
                String title = webElement.getText();
                By edit_button = By.xpath("//p[text()='"+title+"']/following::div[1]/button[1]");
                wait.until(ExpectedConditions.elementToBeClickable(edit_button)).click();

//              wait.until(ExpectedConditions.elementToBeClickable(editDisplayButton)).click();
                CommonMethods.wait(1500);
                ExtentLogger.pass("Hover and clicked Edit button");
                wait.until(ExpectedConditions.visibilityOfElementLocated(displayNameField)).sendKeys(editedName);
                ExtentLogger.pass("Entered New Name: "+editedName);
                wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
                status = true;
                break;
            }
        }
        if(!status)
        {
            ExtentLogger.fail(displayName + " is not reflecting on the Display tab.");
        }
    }

    public void deleteDisplayFromDisplaysTab(String displayName)
    {
        boolean status = false;
        CommonMethods.wait(1500);
        List<WebElement> myList = driver.findElements(displayNameList);

        for (WebElement webElement : myList) {
            if (webElement.getText().equals(displayName)) {
                ExtentLogger.pass(displayName + " is reflecting on the Display tab.");
                action.moveToElement(webElement).perform();
                CommonMethods.wait(1000);
                String title = webElement.getText();
                By delete_button = By.xpath("//p[text()='"+title+"']/following::div[1]/button[2]");
                wait.until(ExpectedConditions.elementToBeClickable(delete_button)).click();
                ExtentLogger.pass("Hover and clicked Delete button");
                CommonMethods.wait(1000);
                wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
                ExtentLogger.pass("Display Deleted");
                status = true;
                break;
            }
        }
        if(!status)
        {
            ExtentLogger.fail(displayName + " is not reflecting on the Display tab.");
        }
    }

    public void selectRecordingFromLivePreviewDropDown()
    {
        wait.until(ExpectedConditions.elementToBeClickable(livePreviewDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(recordings)).click();
        ExtentLogger.pass("Select Dropdown Option: Records and Controls");
    }

    public void createClip(String clip_Title)
    {
        wait.until(ExpectedConditions.elementToBeClickable(createClip)).click();
        ExtentLogger.pass("Click Create Clip");

        action.click(wait.until(ExpectedConditions.elementToBeClickable(clipTitleField))).pause(Duration.ofSeconds(2)).perform();
        action.click(wait.until(ExpectedConditions.visibilityOfElementLocated(clipTitleField))).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(clip_Title).perform();
        ExtentLogger.pass("Entered Title: "+clip_Title);
        CommonMethods.wait(1500);
        action.click(wait.until(ExpectedConditions.visibilityOfElementLocated(beforeIncident))).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys("5").perform();
        CommonMethods.wait(1000);
        action.click(wait.until(ExpectedConditions.visibilityOfElementLocated(afterIncident))).keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys("0").perform();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(createClipButton)).click();
        CommonMethods.wait(3000);
        ExtentLogger.pass("Click Create Clip Button");

    }
}