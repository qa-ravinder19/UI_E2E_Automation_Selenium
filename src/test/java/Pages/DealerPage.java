package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class DealerPage extends BaseClass {

    By addDealerButton = By.xpath("//button[@href='/owner/create/company']");
    By companyName = By.xpath("//input[@name='name']");
    By partnerFirstName = By.xpath("//input[@name='userFirstName']");
    By partnerLastName = By.xpath("//input[@name='userLastName']");
    By partnerEmail = By.xpath("//input[@name='userEmail']");
    By addButton = By.xpath("//button[text()='Add']");
    By userEmailVerificationPopupHeading = By.xpath("//h2");
    By userEmailVerificationPopupclose = By.xpath("//h2/button");

    By acknowledgementMessage = By.xpath("//div[@role='status']");

    By paginationCount = By.xpath("//nav[contains(@class, 'pagination')]/ul/li[4]/a");
    By pagination_next = By.xpath("//nav[contains(@class, 'pagination')]/ul/li[5]/a");
    By updateButton = By.xpath("//button[text()='Update']");
    By assignPlansDescriptions = By.xpath("//div[contains(@class, 'mr-2 truncate')]");
    By assignPlanInputField = By.xpath("//input[@placeholder='Assigned']");
    By assignButton = By.xpath("//button[text()='Assign']");

    public void addDealer(String comName, String partner_first_name, String partner_last_ame, String partner_email) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(addDealerButton)).click();
            ExtentLogger.pass("clicked Add Dealer button");
            wait.until(ExpectedConditions.visibilityOfElementLocated(companyName)).sendKeys(comName);
            ExtentLogger.pass("Entered Company name: " + comName);
            wait.until(ExpectedConditions.visibilityOfElementLocated(partnerFirstName)).sendKeys(partner_first_name);
            ExtentLogger.pass("Entered partner first name: " + partner_first_name);
            wait.until(ExpectedConditions.visibilityOfElementLocated(partnerLastName)).sendKeys(partner_last_ame);
            ExtentLogger.pass("Entered partner last name: " + partner_last_ame);
            wait.until(ExpectedConditions.visibilityOfElementLocated(partnerEmail)).sendKeys(partner_email);
            ExtentLogger.pass("Entered partner email: " + partner_email);
            wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
            ExtentLogger.pass("Clicked Add Button");
            CommonMethods.wait(1500);
            String message = wait.until(ExpectedConditions.visibilityOfElementLocated(userEmailVerificationPopupHeading)).getText();
            wait.until(ExpectedConditions.elementToBeClickable(userEmailVerificationPopupclose)).click();
            if(message.contains("was created successfully"))
            {
                ExtentLogger.pass(message);
            }

        } catch (Exception e) {
            ExtentLogger.fail("Failed to Click Add Dealer");
        }
    }

    public String acknowledgementMessage() {
        String aknowMsg = null;
        aknowMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(acknowledgementMessage)).getText();
        return aknowMsg;
    }


    public void verifyDealer(String comName) {
        By dealerNameFromList = By.xpath("//li/span[text()='" + comName + "']");

        try {
            if (wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).isDisplayed()) {
                String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();
                for (int i = 1; i < Integer.parseInt(pageCount); i++) {
                    if (wait.until(ExpectedConditions.visibilityOfElementLocated(dealerNameFromList)).isDisplayed()) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(dealerNameFromList));
                        ExtentLogger.pass(comName + " Company Name is present in the Dealer list");
                        if (driver.findElement(dealerNameFromList).getText().equals(comName)) {
                            break;
                        }
                    }

                    //Click the next button if the desired value is not on the current page.
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(pagination_next));
                    CommonMethods.wait(1000);
                    wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)).click();
                    CommonMethods.wait(1500);
                }
            }
        } catch (Exception e) {
            if (wait.until(ExpectedConditions.visibilityOfElementLocated(dealerNameFromList)).isDisplayed()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(dealerNameFromList)));
                CommonMethods.wait(1000);
                ExtentLogger.pass(comName + " Company Name is present in the Dealer list");
            } else {
                ExtentLogger.fail(comName + " Company Name not present in the Dealer list");
            }
        }
    }

    public void selectUSerForAssignPlans(String comName) {
        By assignPlansButton = By.xpath("//li/span[text()='" + comName + "']/following::div[1]/button[1]");

        try {
            if (wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).isDisplayed()) {
                String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();
                for (int i = 1; i < Integer.parseInt(pageCount); i++) {
                    if (wait.until(ExpectedConditions.visibilityOfElementLocated(assignPlansButton)).isDisplayed()) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(assignPlansButton));
                        wait.until(ExpectedConditions.visibilityOfElementLocated(assignPlansButton)).click();
                        ExtentLogger.pass(comName + " Company Name is present in the Dealer list");
                        break;

                    }
                    //Click the next button if the desired value is not on the current page.
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(pagination_next));
                    CommonMethods.wait(1000);
                    wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)).click();
                    CommonMethods.wait(1500);
                }
            }
        } catch (Exception e) {
            if (wait.until(ExpectedConditions.visibilityOfElementLocated(assignPlansButton)).isDisplayed()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(assignPlansButton)));
                CommonMethods.wait(1000);
                wait.until(ExpectedConditions.visibilityOfElementLocated(assignPlansButton)).click();
                ExtentLogger.pass(comName + " Company Name is present in the Dealer list");
                ExtentLogger.pass("Clicked Assign Plan Button");
            }
        }
    }

    public void setAssignPlanInputField(String input) {

        List<WebElement> plansInputsField = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(assignPlanInputField));
        List<WebElement> planDescriptions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(assignPlansDescriptions));

        int i = 0;
        for (WebElement planInput : plansInputsField) {
            String planDesc = planDescriptions.get(i).getText();
            planInput.sendKeys(input);
            ExtentLogger.pass("[Input " + planDesc + ": " + input);
            CommonMethods.wait(1000);
            i++;
        }

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(assignButton));
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(assignButton)).click();
        ExtentLogger.pass("Clicked Assign Button");

    }

    public void editDealer(String comName, String editedCompanyName) {
        By editButton = By.xpath("//li/span[text()='" + comName + "']/following::div[1]/button[2]");

        try {
            if (wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).isDisplayed()) {
                String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();

                for (int i = 1; i < Integer.parseInt(pageCount); i++) {
                    if (driver.findElement(editButton).isDisplayed()) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(editButton));
                        ExtentLogger.pass(comName + " Company Name is present in the Dealer list");
                        CommonMethods.wait(1000);
                        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
                        ExtentLogger.pass("Clicked Edit button");
                        CommonMethods.wait(1500);
                        wait.until(ExpectedConditions.visibilityOfElementLocated(companyName)).clear();
                        CommonMethods.wait(1500);
                        wait.until(ExpectedConditions.visibilityOfElementLocated(companyName)).sendKeys(editedCompanyName);
                        ExtentLogger.pass("Assign new Name: " + editedCompanyName);
                        CommonMethods.wait(1500);
                        wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
                        ExtentLogger.pass("Clicked Update button");
                        break;
                    }

                    //Click the next button if the desired value is not on the current page.
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(pagination_next));
                    CommonMethods.wait(1000);
                    wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)).click();
                    CommonMethods.wait(1500);
                }
            }
        } catch (Exception e) {
            if (wait.until(ExpectedConditions.visibilityOfElementLocated(editButton)).isDisplayed()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(editButton));
                ExtentLogger.pass(comName + " Company Name is present in the Dealer list");
                CommonMethods.wait(1000);
                wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
                ExtentLogger.pass("Clicked Edit button");
                CommonMethods.wait(1500);
                wait.until(ExpectedConditions.visibilityOfElementLocated(companyName)).clear();
                CommonMethods.wait(1500);
                wait.until(ExpectedConditions.visibilityOfElementLocated(companyName)).sendKeys(editedCompanyName);
                ExtentLogger.pass("Assign new Name: " + editedCompanyName);
                CommonMethods.wait(1500);
                wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
                ExtentLogger.pass("Clicked Update button");
            }
        }
    }

    public void deleteCustomer(String comName) {
        By deleteButton = By.xpath("//li/span[text()='" + comName + "']/following::div[1]/button[3]");

        try {
            if (wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).isDisplayed()) {
                String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();

                for (int i = 1; i < Integer.parseInt(pageCount); i++) {
                    if (driver.findElement(deleteButton).isDisplayed()) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(deleteButton));
                        ExtentLogger.pass(comName + " Company Name is present in the Customer list");
                        CommonMethods.wait(1000);
                        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
                        ExtentLogger.pass("Clicked Delete button");
                        driver.switchTo().alert().accept();
                        String aknMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(acknowledgementMessage)).getText();
                        CommonMethods.wait(1500);
                        if (aknMsg.contains("delete")) {
                            ExtentLogger.pass("Customer Deleted");
                        } else {
                            ExtentLogger.fail("Customer Not Deleted [" + aknMsg + "]");
                        }
                        break;
                    }

                    //Click the next button if the desired value is not on the current page.
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(pagination_next));
                    CommonMethods.wait(1000);
                    wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)).click();
                    CommonMethods.wait(1500);
                }
            }
        } catch (Exception e) {
            if (wait.until(ExpectedConditions.visibilityOfElementLocated(deleteButton)).isDisplayed()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(deleteButton));
                ExtentLogger.pass(comName + " Company Name is present in the Customer list");
                CommonMethods.wait(1000);
                wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
                ExtentLogger.pass("Clicked Delete button");
                driver.switchTo().alert().accept();
                String aknMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(acknowledgementMessage)).getText();
                CommonMethods.wait(1500);
                if (aknMsg.contains("delete")) {
                    ExtentLogger.pass("Customer Deleted");
                } else {
                    ExtentLogger.fail("Customer Not Deleted [" + aknMsg + "]");
                }
            }
        }
    }

}
