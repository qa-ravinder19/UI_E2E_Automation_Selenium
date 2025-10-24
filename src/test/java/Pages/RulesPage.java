package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RulesPage extends BaseClass {
    By addNewRuleButton = By.xpath("//button[text()='Add Alert Rule']");
    By ruleNameInputField = By.xpath("//input[@name='name']");
    By selectRuleSiteButton = By.xpath("//label[text()='Select site']//following::button[1]");
    By selectCameraDropdownIcon = By.xpath("(//label[text()='Select cameras']//following::div/*[local-name()='svg'])[1]");
    By ruleSelectTimeDateIcon = By.xpath("(// div[text()='Every Day - All Day'])[1]// following::*[local-name()='svg'][1]");
    By saveScheduleButton = By.xpath("//button[text()='Save Schedule']");
    By ruleRecipientInputField = By.xpath("//input[@name='recipients']");
    By createAlertButton = By.xpath("//button[text()='Create alert']");
    By rulesTable = By.xpath("(//table/tbody/tr[1]/td//button)[1]");
    By rulesNameList = By.xpath("//table/tbody/tr/td[1]//span");
    By rulesTablePagination = By.xpath("//nav[@role='navigation']/ul");
    By lastTableSetPaginationCount = By.xpath("//nav[@role='navigation']/ul/li/a[@aria-label='Go to next page']//preceding::li[1]/a");
    By rulesTablePaginationNextButton = By.xpath("//nav[@role='navigation']/ul/li/a[@aria-label='Go to next page']");
    By getCameraSelectedForRule = By.xpath("//label[text()='Select cameras']/following::div/span");
    By getRecipientsForRule = By.xpath("//label[text()='Recipients']/following::input");
    By getNotificationAlerts = By.xpath("//label[contains(text(),'notify ')]/following::div[2]");
    By editNotificationAlert = By.xpath("//label[contains(text(),'notify ')]/following::div/*[local-name()='svg']");
    By editNotificationType = By.xpath("//label[text()='Notification Type']/following::button[1]");
    By applyChangesForRule = By.xpath("//button[text()='Apply']");
    By cancelEditPopup = By.xpath("//button[text()='Cancel']");
    By confirmRuleDeletion = By.xpath("//button[text()='Delete']");
    By searchBarForRule = By.xpath("//input[@placeholder='Enter alerts name']");
    By ruleTableData = By.xpath("//input[@placeholder='Enter alerts name']/following::table//tr");
    By alertsTypeDropdown = By.xpath("//label[text()='Alert trigger']//following::button/*[local-name()='svg']");
    By getAlertType = By.xpath("//label[text()='Alert trigger']/following::button[1]/span");
    By lastEmail = By.xpath("//div[@class='ha']/h2//following::div[@role='list']//div[@role='listitem'][last()]");
    By subscriptionLink = By.xpath("//div[@class='ha']/h2//following::div[@role='list']//div[@role='listitem'][last()]//p/a");

    // Validation message locators
    By val_msg_ruleName = By.xpath("//input[@placeholder='Enter alert rule name']/following::div[@class='text-red-600 text-sm'][1]");
    By val_msg_site = By.xpath("//input[@placeholder='Enter alert rule name']/following::div[@class='text-red-600 text-sm'][2]");
    By val_msg_cam = By.xpath("//input[@placeholder='Enter alert rule name']/following::div[@class='text-red-600 text-sm'][2]");

    String alertTimeFromDropdown = "//label[text()='%s']/following::button[1]";
    String alertTimeToDropdown = "//label[text()='Monday']/following::button[2]";
    String selectTime = "//div/span[text()='%s']";
    String selectCustomNotification = "//label[text()='%s']/preceding::input[1]";
    String SelectAlertType = "//div/span[text()='%s']";
    String cameraCheckbox = "//div/span[text()='%s']//preceding::div[1]";
    /**
     * initialize hashmap for storing validation values as true with Keys and Value pair if message is display
     * Key = validation message for targeted locators
     * Value = true (if display)
     */
    Map<String, Boolean> map = new HashMap<String, Boolean>();

    public void clickAddNewRuleButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addNewRuleButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(ruleNameInputField));
        ExtentLogger.pass("Clicked the add new rule button");
    }

    public void enterRuleName(String ruleName) {
        wait.until(ExpectedConditions.elementToBeClickable(ruleNameInputField)).clear();
        driver.findElement(ruleNameInputField).sendKeys(ruleName);
        ExtentLogger.pass("Entered rule name as: " + ruleName);
    }

    public void selectRuleSite(String siteName) {
        wait.until(ExpectedConditions.elementToBeClickable(selectRuleSiteButton)).click();
        CommonMethods.wait(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/span[text()='" + siteName + "']"))).click();
        ExtentLogger.pass("selected the first site for rule");
    }

    public void selectCameraForRule(String cameraToSelect) {
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(selectCameraDropdownIcon)).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(String.format(cameraCheckbox, cameraToSelect)))).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(selectCameraDropdownIcon)).click();
        CommonMethods.wait(1000);
        ExtentLogger.pass("Selected " + cameraToSelect + " as camera for rule");
    }

    public void selectAllDayScheduleForRule() {
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(ruleSelectTimeDateIcon)).click();
        CommonMethods.wait(1000);
        ExtentLogger.pass("Selected all day schedule option for rule");
    }

    public void saveRuleScheduleDetails() {
        wait.until(ExpectedConditions.elementToBeClickable(saveScheduleButton)).click();
        CommonMethods.wait(1000);
        ExtentLogger.pass("Saved the rule schedule details");
    }

    public void enterRuleRecipientEmailOrPhone(String emailOrPhone) {
        wait.until(ExpectedConditions.elementToBeClickable(ruleRecipientInputField)).clear();
        driver.findElement(ruleRecipientInputField).sendKeys(emailOrPhone);
        ExtentLogger.pass("Added " + emailOrPhone + " as rule recipient");
    }

    public void selectAlertType(String alertType) {
        wait.until(ExpectedConditions.elementToBeClickable(alertsTypeDropdown)).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(String.format(SelectAlertType, alertType)))).click();
        CommonMethods.wait(1000);
    }

    public void clickCreateAlertButton() {
        wait.until(ExpectedConditions.elementToBeClickable(createAlertButton)).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(rulesTable));
        ExtentLogger.pass("Clicked the create alert button");
    }

    public void verifyRuleFromRulesTable(String ruleToVerify) {
        boolean status = false;
        wait.until(ExpectedConditions.elementToBeClickable(rulesTable));
        try {
            CommonMethods.wait(1000);
            //Get the rules table pagination count.
            waitForElement.until(ExpectedConditions.visibilityOfElementLocated(rulesTablePagination));
            String paginationCount = driver.findElement(lastTableSetPaginationCount).getText();
            int loopCount = Integer.parseInt(paginationCount);
            //Set a loop for the pages count.
            for (int i = 1; i <= loopCount; i++) {
                CommonMethods.wait(1000);
                //Store the web elements of the page in a list
                List<WebElement> users = driver.findElements(rulesNameList);
                //Iterate through each element of the list
                for (WebElement ele : users) {
                    if (ele.getText().contains(ruleToVerify)) {
                        ExtentLogger.pass(ruleToVerify + " rule is present in the rules list");
                        status = true;
                        break;
                    }
                }
                if (status) {
                    break;
                }
                //Click the next button if the desired value is not on the current page.
                wait.until(ExpectedConditions.elementToBeClickable(rulesTablePaginationNextButton)).click();
                CommonMethods.wait(2000);
            }
        } catch (Exception ex) {
            CommonMethods.wait(1000);
            List<WebElement> users = driver.findElements(rulesNameList);
            for (WebElement ele : users) {
                if (ele.getText().contains(ruleToVerify)) {
                    ExtentLogger.pass(ruleToVerify + " rule is present in the rules list");
                    status = true;
                    break;
                }
            }
        }
        if (!status) {
            ExtentLogger.fail(ruleToVerify + " rule not found in the rules table");
            Assert.fail(ruleToVerify + " rule not found in the rules table");
        }
    }

    public void searchTheRuleFromRulesTable(String ruleToVerify) {
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(ruleTableData));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(searchBarForRule));
        element.click();
        element.clear();
        element.sendKeys(Keys.ENTER);
        CommonMethods.wait(3000);
        wait.until(ExpectedConditions.elementToBeClickable(rulesTable));
        element.sendKeys(ruleToVerify + Keys.ENTER);
        CommonMethods.wait(2000);
    }

    public void editRuleFromRulesTable(String ruleToVerify) {
        WebElement a = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//table/tbody/tr/td[1]//span[text()='" + ruleToVerify + "']/following::button[1]")));
        a.click();
        CommonMethods.wait(2000);
    }

    public void verifyCameraForRule(String cameraToSelect) {
        try {
            WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(getCameraSelectedForRule));
            if (ele.getText().equals(cameraToSelect)) {
                ExtentLogger.pass(cameraToSelect + " is selected for the rule");
            } else {
                ExtentLogger.fail("The selected camera is not reflecting for the rule");
            }
        } catch (Exception e) {
            closeTheEditPopup();
        }
    }

    public void verifyRecipientsForRule(String emailOrPhone) {
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(getRecipientsForRule));
        String value = ele.getAttribute("value");
        if (value.equals(emailOrPhone)) {
            ExtentLogger.pass(emailOrPhone + " is same as we entered");
        } else {
            ExtentLogger.fail("The email or phone is not correct");
        }
    }

    public void verifyAlertTypeForRule(String alertType) {
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(getAlertType));
        String value = ele.getText();

        if (value.equals(alertType)) {

            ExtentLogger.pass(alertType + " is same as we entered");
        } else {
            ExtentLogger.fail("The alert type is not correct");
        }
    }

    public void verifyNotificationAlertsForRule() {
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(getNotificationAlerts));
        try {
            if (ele.getText().contains("Every Day - All Day")) {
                ExtentLogger.pass("Notification are set correctly as we entered");
            } else {
                ExtentLogger.fail("Notification are not set correct");
            }
        } catch (Exception e) {
            closeTheEditPopup();
        }
    }

    public void verifyNotificationForCustomDays(String day, String startTime, String endTime) {
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(getNotificationAlerts));
        try {
            if (ele.getText().equals(day + " - " + startTime + " to " + endTime)) {
                ExtentLogger.pass("Notifications for alerts edited successfully");
            } else {
                ExtentLogger.fail("Notification are not set correct");
            }
        } catch (Exception e) {
            closeTheEditPopup();
        }
    }

    public void editNotificationSchedule(String day, String startTime, String endTime) {
        wait.until(ExpectedConditions.elementToBeClickable(editNotificationAlert)).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(editNotificationType)).click();
        CommonMethods.wait(1000);
        action.moveToElement(driver.findElement(editNotificationType)).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(String.format(selectCustomNotification, day)))).click();
        CommonMethods.wait(1000);
        selectTimeForAlert(day, startTime, endTime);
        ExtentLogger.pass("Selected Monday and all day for notifications alerts for rule");
        saveRuleScheduleDetails();
        applyChanges();
    }

    public void selectTimeForAlert(String day, String startTime, String endTime) {

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(String.format(alertTimeFromDropdown, day)))).click();
        CommonMethods.wait(1000);
        //Select the start time.
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(String.format(selectTime, startTime)))).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(String.format(alertTimeToDropdown, day)))).click();
        CommonMethods.wait(1000);
        //Select the end time
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(String.format(selectTime, endTime)))).click();

    }

    private void applyChanges() {
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(applyChangesForRule)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Alert was updated successfully']")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[text()='Alert was updated successfully']")));
    }

    public void closeTheEditPopup() {
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(cancelEditPopup)).click();
    }

    public void deleteRule(String ruleToVerify) {
        WebElement a = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//table/tbody/tr/td[1]//span[text()='" + ruleToVerify + "']/following::button[2]")));
        a.click();
        CommonMethods.wait(2000);
    }

    public void confirmDeletion() {
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(confirmRuleDeletion)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Alert was deleted successfully']")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[text()='Alert was deleted successfully']")));
    }

    public void emailTest() {

        try {
            // Open a new tab
            ((JavascriptExecutor) driver).executeScript("window.open();");
            // Get the window handles
            var tabs = driver.getWindowHandles();
            ArrayList<String> tabList = new ArrayList<>(tabs);
            // Switch to the new tab
            driver.switchTo().window(tabList.get(1));
            driver.get("https://mail.google.com/");
            // Log in to Gmail
            WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifierId")));
            emailField.sendKeys("tqa4712@gmail.com");
            WebElement nextButton = driver.findElement(By.id("identifierNext"));
            nextButton.click();
            WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("Passwd")));
            passwordField.sendKeys("Sss1234!");
            WebElement passwordNextButton = driver.findElement(By.id("passwordNext"));
            passwordNextButton.click();

            // Wait for the inbox to load
            wait.until(ExpectedConditions.titleContains("Inbox"));
            ExtentLogger.pass("Email logged in successfully.");
            // Access the latest email
            WebElement latestEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".zA")));
            latestEmail.click();
            // Get the subject of the latest email
            WebElement emailSubject = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='ha']/h2")));
            System.out.println("Latest email subject: " + emailSubject.getText());
            if (emailSubject.getText().contains("AWS Notification")) {
                ExtentLogger.pass(emailSubject.getText() + "Successfully fetched");
                // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='ha']/h2//following::div[@role='list']")));
                wait.until(ExpectedConditions.visibilityOfElementLocated(lastEmail));
                WebElement ele = wait.until(ExpectedConditions.presenceOfElementLocated(subscriptionLink));
                String link = ele.getAttribute("href");
                CommonMethods.wait(3000);
                driver.navigate().to(link);
                ExtentLogger.pass("Subscription confirmed");
                CommonMethods.wait(3000);
            } else {
                ExtentLogger.fail("Latest email is not from AWS");
            }

            driver.switchTo().window(tabList.get(0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Validation message verification methods
    public void validationMessageRuleNameField() {
        //conditions if message displayed and message texts is related
        if ((wait.until(ExpectedConditions.elementToBeClickable(val_msg_ruleName)).isDisplayed()) && (wait.until(ExpectedConditions.elementToBeClickable(val_msg_ruleName)).getText().contains("not be empty"))) {
            map.put("val_msg_ruleName", true);
            ExtentLogger.pass("Validation Message displayed for Rule name >> " + driver.findElement(val_msg_ruleName).getText());
        }
    }

    public void validationMessageSiteField() {
        //conditions if message displayed and message texts is related
        if (driver.findElement(val_msg_site).isDisplayed() && driver.findElement(val_msg_site).getText().contains("site")) {
            map.put("val_msg_site", true);
            ExtentLogger.pass("Validation Message displayed for Site >> " + driver.findElement(val_msg_site).getText());
        }
    }

    public void validationMessageCameraField() {
        //conditions if message displayed and message texts is related
        if (driver.findElement(val_msg_cam).isDisplayed() && driver.findElement(val_msg_cam).getText().contains("camera")) {
            map.put("val_msg_cam", true);
            ExtentLogger.pass("Validation Message displayed for Camera >> " + driver.findElement(val_msg_cam).getText());
        }
    }

    // return count of running methods for validation if message is displayed
    public int validationMessageCountRulePage() {
        int size = map.size();
        return size;
    }
}