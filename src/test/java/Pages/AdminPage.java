package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AdminPage extends BaseClass {

    By paginationCount = By.xpath("//nav[contains(@class, 'pagination')]/ul/li[4]/a");
    By pagination_next = By.xpath("//nav[contains(@class, 'pagination')]/ul/li[5]/a");
    By acknowledgementMessage = By.xpath("//div[@role='status']");

    public void deleteDealer(String comName)
    {
        By deleteButton = By.xpath("//li/span[text()='"+comName+"']/following::div[1]/button[3]");

        try {
            if (wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).isDisplayed()) {
                String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();

                for (int i = 1; i < Integer.parseInt(pageCount); i++) {
                    if (driver.findElement(deleteButton).isDisplayed()) {
                        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(deleteButton));
                        ExtentLogger.pass(comName + " Company Name is present in the Dealer list");
                        CommonMethods.wait(1000);
                        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
                        ExtentLogger.pass("Clicked Delete button");
                        String aknMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(acknowledgementMessage)).getText();
                        CommonMethods.wait(1500);
                        if(aknMsg.contains("delete")) {
                            ExtentLogger.pass("Dealer Deleted");
                        }
                        else{
                            ExtentLogger.fail("Dealer Not Deleted ["+aknMsg+"]");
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
        }
        catch (Exception e)
        {
            if(wait.until(ExpectedConditions.visibilityOfElementLocated(deleteButton)).isDisplayed()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(deleteButton));
                ExtentLogger.pass(comName + " Company Name is present in the Dealer list");
                CommonMethods.wait(1000);
                wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
                ExtentLogger.pass("Clicked Delete button");
                String aknMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(acknowledgementMessage)).getText();
                CommonMethods.wait(1500);
                if(aknMsg.contains("delete")) {
                    ExtentLogger.pass("Dealer Deleted");
                }
                else{
                    ExtentLogger.fail("Dealer Not Deleted ["+aknMsg+"]");
                }
            }
        }
    }
}
