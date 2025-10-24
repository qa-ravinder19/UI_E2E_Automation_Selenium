package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class SitesPage extends BaseClass {
    By AddSite = By.xpath("//button[text()='Add Site']");
    By AddSiteName = By.xpath("//input[@name='siteNames.0']");
    By Address = By.xpath("//input[@placeholder='Enter your address']");
    By CreateSite = By.xpath("//button[text()='Create Site']/span");
    By SearchField = By.xpath("//button[text()='Add Site']/preceding::input[1]");
    By DeleteButton = By.xpath("//h2[text()='Delete site']/following::button[text()='Delete']");

    By groupSiteCheckbox = By.xpath("//span[text()='Group of sites']");
    By select1stSuggestionAsEnteredAddress = By.xpath("//div[@class='pac-item']/span[2]/span[contains(text(), '2512 Nicholas St')]");
    By editSiteButton = By.xpath("//div[contains(@class, 'scrollbar')]/following::button[contains(@class, 'MuiIconButton')][3]");
    By saveButtonEditPopup = By.xpath("//button[text()='Save']");
    By siteNameFieldEditPopup = By.xpath("//input[@name='name']");

    public void clickAddSite() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'site-card')]")));
        wait.until(ExpectedConditions.elementToBeClickable(AddSite)).click();
        ExtentLogger.pass("Click Add Sites");
    }

    public void addSite_V2(String siteName) {
        wait.until(ExpectedConditions.elementToBeClickable(AddSiteName)).sendKeys(siteName);
        ExtentLogger.pass("Add Site Name: " + siteName);
    }

    public void ClickAndAddAddress(String addressDetail) {
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(groupSiteCheckbox)).click();
        CommonMethods.wait(2000);
        addAddress(addressDetail);
        CommonMethods.wait(1000);
        ExtentLogger.pass("Add Site Address");
    }

    private void addAddress(String address) {
        wait.until(ExpectedConditions.elementToBeClickable(Address)).sendKeys(address);
        CommonMethods.wait(1000);
        WebElement element = driver.findElement(select1stSuggestionAsEnteredAddress);
        String js = "arguments[0].style.height='auto'; arguments[0].style.visibility='visible';";
        ((JavascriptExecutor) driver).executeScript(js, element);
        CommonMethods.wait(500);
        element.click();
        CommonMethods.wait(2000);
    }


    public void createSite() {
        WebElement element = driver.findElement(CreateSite);

        // Scroll into view using JavaScript
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);

        // Check if the element is displayed and enabled
        if (element.isDisplayed() && element.isEnabled()) {

            Actions actions = new Actions(driver);
            actions.moveToElement(element).click().perform();
            CommonMethods.wait(1000);
        } else {
            System.out.println("Element is not interactable");
        }
    }

    public void searchSite(String siteName) {
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(SearchField)).sendKeys(siteName + Keys.ENTER);
        ExtentLogger.pass("Search the site.");
        CommonMethods.wait(1000);
    }


    public void hoverSiteAndDelete(String siteName) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='" + siteName + "']")));
        action.moveToElement(element).perform();
        ExtentLogger.pass("Hover on Site: " + siteName);
        CommonMethods.wait(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='" + siteName + "']/following::button[3]"))).click();
        ExtentLogger.pass("Click the delete icon for the created site.");
    }

    public void hoverSiteAndDelete_V2(String siteName) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='" + siteName + "']")));
        action.moveToElement(element).perform();
        CommonMethods.wait(2000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class, 'scrollbar')]/following::button[contains(@class, 'MuiIconButton')][4]"))).click();
        ExtentLogger.pass("Click the delete icon for the created site.");
    }

    public void confirmDeletion() {
        wait.until(ExpectedConditions.elementToBeClickable(DeleteButton)).click();
        CommonMethods.wait(2000);
        ExtentLogger.pass("Confirm the deletion of the site.");
    }

    public void hoverAndEditCreatedSite(String siteName, String editedName) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='" + siteName + "']")));
        action.moveToElement(element).perform();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(editSiteButton)).click();
        ExtentLogger.pass("Clicked Edit Button");
        wait.until(ExpectedConditions.elementToBeClickable(siteNameFieldEditPopup)).sendKeys(editedName);
        ExtentLogger.pass("Site Name Edit");
        CommonMethods.wait(1000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(saveButtonEditPopup));
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(saveButtonEditPopup)).click();
        ExtentLogger.pass("Clicked Save Button");
        CommonMethods.wait(2000);
    }

    public String verifyContent(String siteNameEdited) {
        String value = null;
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='" + siteNameEdited + "']")));
        action.moveToElement(element).perform();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(editSiteButton)).click();
        value = wait.until(ExpectedConditions.elementToBeClickable(siteNameFieldEditPopup)).getAttribute("value");
        ExtentLogger.pass("Clicked Edit Button");
        CommonMethods.wait(1000);

        return value;
    }

    By totalSites = By.xpath("//div[contains(@class, 'MuiBox-root css-a74d04')]");

    public int getSitesCount()
    {
        List<WebElement> sites = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(totalSites));
        return sites.size();
    }
}