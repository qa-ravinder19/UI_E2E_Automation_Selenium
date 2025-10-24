package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.ArrayList;
import java.util.List;

public class AlertsPage extends BaseClass {
    By ruleNameFilterDropdown = By.xpath("(//button[@role='combobox'])[2]");
    By searchRuleTableFilterInputField = By.xpath("//input[contains(@placeholder,'Search rule')]");
    By getRecordInTable =  By.xpath("//table/tbody/tr[1]/td[1]");
    By ruleSiteFilterDropdown = By.xpath("(//button[@role='combobox'])[1]");
    By ruleCameraFilterDropdown = By.xpath("//button/div/span[text()='Camera: All']");
    By ruleUpdatedDropdown = By.xpath("//button/div/span[contains(text(),'days')]");

    By timeCapture = By.xpath("//table/tbody//tr/td[1]/div");
    By reviewSectionCloseButton = By.xpath("//h4/following::button[1]");
    By previewButton = By.xpath("//button[text()='Preview']");
    By doneButton = By.xpath("//button[text()='Done']");
    By live = By.xpath("//div[contains(@id,'player')]//div[@class='cloudplayer-live-container']");


    public void filterAlertsTableByRuleNameFilter(String ruleName) {
        wait.until(ExpectedConditions.elementToBeClickable(ruleNameFilterDropdown)).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(searchRuleTableFilterInputField)).clear();
        driver.findElement(searchRuleTableFilterInputField).sendKeys(ruleName);
        CommonMethods.wait(1000);
        action.moveToElement(driver.findElement(searchRuleTableFilterInputField)).sendKeys(Keys.ENTER).perform();
        CommonMethods.wait(1000);
        ExtentLogger.pass("Filters alerts table by rule name filter setting rule as: " + ruleName);
    }

    public void filterAlertsTableBySiteName(String site)
    {   wait.until(ExpectedConditions.elementToBeClickable(ruleSiteFilterDropdown)).click();
        CommonMethods.wait(1000);
        WebElement element= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@placeholder,'Search site')]")));
        element.clear();
        element.sendKeys(site);
        element.sendKeys(Keys.ENTER);
        ExtentLogger.pass("Filters alerts table by site name filter setting rule as: " + site);
    }

    public void filterAlertsTableByCameraName(String camera)
    {   wait.until(ExpectedConditions.elementToBeClickable(ruleCameraFilterDropdown)).click();
        CommonMethods.wait(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button/div/span[text()='Camera: All']/following::div/span[text()='" + camera + "']"))).click();
        CommonMethods.wait(3000);
    }

    public void filterAlertsTableByDays()
    {   wait.until(ExpectedConditions.elementToBeClickable(ruleUpdatedDropdown)).click();
        CommonMethods.wait(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button/div/span[contains(text(),'days')]/following::div/span[text()='Last 7 days']"))).click();
        CommonMethods.wait(1000);
    }

    public void verifyNoRecordInAlertsTable(String ruleName)
    {
           WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(getRecordInTable));
           if (element != null && element.getText().equals("No results."))
            {
               ExtentLogger.fail("No results found");
            }

            else
            {
                ExtentLogger.fail("No record is there.");
            }
    }

    public String getAlertTimeAndStatus()
    {
        boolean status = false;
        String alertTime = null;
        String statusAs = null;
        CommonMethods.wait(2000);
        List<WebElement> webElementList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(timeCapture));

        for(WebElement ele : webElementList) {
            String time = ele.getText();

            By statusElement = By.xpath("//div[text()='" + time + "']/following::td[3]/div/div");
            statusAs = wait.until(ExpectedConditions.visibilityOfElementLocated(statusElement)).getText();

            if (statusAs.equals("Review")) {
                ExtentLogger.pass("Status for " + time + " is " + statusAs);
                alertTime = time;
                status = true;
                break;
            }
        }
        if(!status) {
            ExtentLogger.fail("Status for all present alert: " + statusAs);
        }
        return alertTime;
    }

    public void verifyStatusAsProcessing(String time)
    {
        By statusElement = By.xpath("//div[text()='"+time+"']/following::td[3]/div/div");
        String statusAs = wait.until(ExpectedConditions.visibilityOfElementLocated(statusElement)).getText();
        ExtentLogger.pass("Status for "+time+" is "+statusAs);

        By reviewButton = By.xpath("//div[text()='"+time+"']/following::td[4]/button");
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(reviewButton)).click();
        ExtentLogger.pass("Clicked Review Button");
        CommonMethods.wait(3000);

        statusAs = wait.until(ExpectedConditions.visibilityOfElementLocated(statusElement)).getText();

        if(statusAs.equals("Processing"))
        {
            ExtentLogger.pass("Status for "+time+" changed to "+statusAs);
        }
        else {
            ExtentLogger.fail("Status for " + time + " = " + statusAs);
        }

        wait.until(ExpectedConditions.elementToBeClickable(reviewSectionCloseButton)).click();
        ExtentLogger.pass("Review Section Closed");
        CommonMethods.wait(3000);

        statusAs = wait.until(ExpectedConditions.visibilityOfElementLocated(statusElement)).getText();

        if(statusAs.equals("Review"))
        {
            ExtentLogger.pass("Status for "+time+" changed to "+statusAs);
        }
        else {
            ExtentLogger.fail("Status for " + time + " = " + statusAs);
        }
    }

    public void verifyStatusAsProcessed(String time)
    {
        By statusElement = By.xpath("//div[text()='"+time+"']/following::td[3]/div/div");
        String statusAs = wait.until(ExpectedConditions.visibilityOfElementLocated(statusElement)).getText();
        ExtentLogger.pass("Status for "+time+" is "+statusAs);

        By reviewButton = By.xpath("//div[text()='"+time+"']/following::td[4]/button");
        CommonMethods.wait(1000);

        wait.until(ExpectedConditions.elementToBeClickable(reviewButton)).click();
        ExtentLogger.pass("Clicked Review Button");

        wait.until(ExpectedConditions.visibilityOfElementLocated(doneButton)).click();
        ExtentLogger.pass("Clicked Done Button");
        CommonMethods.wait(3000);

        statusAs = wait.until(ExpectedConditions.elementToBeClickable(statusElement)).getText();
        if(statusAs.equals("Processed"))
        {
            ExtentLogger.pass("Status for "+time+" changed to "+statusAs);
        }
        else
        {
            ExtentLogger.fail("Status for "+time+" = "+statusAs);
        }
    }

    public void verifyPreviewScreen(String time) {

        By reviewButton = By.xpath("//div[text()='"+time+"']/following::td[4]/button");
        CommonMethods.wait(2000);

        wait.until(ExpectedConditions.elementToBeClickable(reviewButton)).click();
        ExtentLogger.pass("Clicked Review Button");
        wait.until(ExpectedConditions.elementToBeClickable(previewButton)).click();
        ExtentLogger.pass("Clicked Preview Button");
        CommonMethods.wait(1000);

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        CommonMethods.wait(3000);

        if(wait.until(ExpectedConditions.visibilityOfElementLocated(live)).isDisplayed())
        {
            ExtentLogger.pass("Navigated to Preview Screen");
            ExtentLogger.pass("URL: "+driver.getCurrentUrl());
        }
        else {
            ExtentLogger.fail("Failed to navigate to Preview Screen");
        }
    }

    public List<String> capture5RecentAlerts()
    {
        List<String> list = new ArrayList<>();
        CommonMethods.wait(2000);
        List<WebElement> webElementList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(timeCapture));
        int listSize = 1;
        for(WebElement ele : webElementList) {
            String time = ele.getText();
            list.add(time);
            if(listSize==5)
            {
                break;
            }
            listSize ++;
        }
        return list;
    }
}

