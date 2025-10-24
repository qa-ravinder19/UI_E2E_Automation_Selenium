package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;

public class ForgotPasswordPage extends BaseClass {

    ArrayList<String> tabList;

    By emailField = By.xpath("//input[@id='email']");
    By sendLinkButton = By.xpath("//button[text()='Send reset link']");
    By validationForUnregisterEmail = By.xpath("//p[contains(@class,'text-red')]");

    public void sendLink(String email)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        ExtentLogger.pass("Entered Email: "+email);
        wait.until(ExpectedConditions.elementToBeClickable(sendLinkButton)).click();
        ExtentLogger.pass("Click On Send Link Button");
    }

    public void sendLinkWithWrongEmail(String email)
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
        ExtentLogger.pass("Entered Un-register Email: "+email);
        wait.until(ExpectedConditions.elementToBeClickable(sendLinkButton)).click();
        ExtentLogger.pass("Click On Send Link Button");
        ExtentLogger.pass("Validation message appears: "+wait.until(ExpectedConditions.elementToBeClickable(validationForUnregisterEmail)).getText());
    }

    public void gmailLogin()
    {
        try {
            // Open a new tab
            ((JavascriptExecutor) driver).executeScript("window.open();");
            // Get the window handles

            tabList = new ArrayList<String>(driver.getWindowHandles());
            // Switch to the new tab
            driver.switchTo().window(tabList.get(1));
            driver.get("https://mail.google.com/");
            // Log in to Gmail
            WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifierId")));
            emailField.sendKeys(Properties.emailForForgot);
            WebElement nextButton = driver.findElement(By.id("identifierNext"));
            nextButton.click();
            WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("Passwd")));
            passwordField.sendKeys(Properties.emailPasswordForForgot);
            WebElement passwordNextButton = driver.findElement(By.id("passwordNext"));
            passwordNextButton.click();

            // Wait for the inbox to load
            wait.until(ExpectedConditions.titleContains("Inbox"));
            ExtentLogger.pass("Email logged in successfully.");
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void linkVerificationFromLastEmail() {

        try {
            // Access the latest email
            WebElement latestEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".zA")));
            latestEmail.click();

            // Get the subject of the latest email
            WebElement emailSubject = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='ha']/h2")));

            if (emailSubject.getText().contains("Reset password")) {
                ExtentLogger.pass(emailSubject.getText()+ " Successfully fetched");

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("// div[@class='ha']/ h2// following::div[@role='list']// div[@role='listitem'][last()]")));

                WebElement ele = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='ha']/ h2// following::div[@role='list']// div[@role='listitem'][last()]//p/a")));

                String link = ele.getAttribute("href");
                CommonMethods.wait(3000);
                driver.navigate().to(link);
                CommonMethods.wait(2000);
                String linkVerification = driver.getCurrentUrl();

                if(linkVerification.contains("/auth/change-password"))
                {
                    ExtentLogger.pass("Captured Reset Password link redirection. Link: "+ linkVerification);
                }
                else
                {
                    ExtentLogger.fail("Failed to capture Reset Password link");
                }

            }
            else {
                ExtentLogger.fail("Latest email is not for Reset password");
            }
            driver.switchTo().window(tabList.get(0));
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
