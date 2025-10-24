package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CamerasPage extends BaseClass {

    By addCameraButton = By.xpath("//button[text()=' Add cam']");
    By selectSite = By.xpath("//button[text()='Select Site']");
    By searchSiteField = By.xpath("//input[@placeholder='Search site...']");
    By timeZoneDropdown = By.xpath("//button[text()='Select time zone']");
    By timeZoneAsAsiaKolkata = By.xpath("//div[text()='(GMT+5:30) Asia/Kolkata (UTC+05:30)']");
    By camNameField = By.xpath("//input[@id='cameraName']");
    By cameraSerialNumberField = By.xpath("//input[@id='serialNumber']");
    By cameraMacAddressField = By.xpath("//input[@id='mac']");
    By nextStepButton = By.xpath("//button[text()='Next step']");
    By planSelectAsNoPlan = By.xpath("//h3[text()='No plan']");
    By applyButton = By.xpath("//button[text()='Apply']");
    By cameraListFromTable = By.xpath("//table/tbody/tr/td[3]/div");
    By ipCamRadioButton = By.xpath("//span[text()='Directly by IP address']");
    By ipAddressField = By.xpath("//input[@id='ipAddress']");
    By httpPortField = By.xpath("//input[@id='http']");
    By RTSPPortField = By.xpath("//input[@id='rtsp']");
    By cameraUsernameIP = By.xpath("//input[@id='cameraUsername']");
    By cameraPasswordIP = By.xpath("//input[@id='cameraPassword']");
    By paginationCount = By.xpath("//nav[contains(@class, 'pagination')]/ul/li[4]/a");
    By pagination_next = By.xpath("//nav[contains(@class, 'pagination')]/ul/li[5]/a");
    By connectionTabButton = By.xpath("//div[@role='tablist']/button[text()='connection']");
    By editCameraButton = By.xpath("//button[text()='Edit Camera']");
    By cameraRemove = By.xpath("//div[@dir='ltr']/div[4]");
    By confirmDeletion = By.xpath("//h2[text()='Delete Camera']/following::button[text()='Delete']");
    By noCameraAddedMessage = By.xpath("//h3[text()='No Cameras Added']");
    By totalOnlineCameraFromTable = By.xpath("//table/tbody/tr/td[4]/div/div/p");
    By totalOfflineCameraFromTable = By.xpath("//table/tbody/tr/td[4]/div/div/p");
    By totalCameraWithRecording = By.xpath("//table/tbody/tr/td[5]");

    public void clickOnAddCameraButton() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(addCameraButton)).click();
        ExtentLogger.pass("Clicked Add Cam Button");
    }

    public void selectCameraWithIP() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ipCamRadioButton)).click();
        ExtentLogger.pass("clicked IP Address Radio Button");
    }

    public void selectSiteForCamera(String siteName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectSite)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchSiteField)).sendKeys(siteName, Keys.ENTER);
        ExtentLogger.pass("Site Selected: " + siteName);
    }

    public void selectTimeZone() {

        wait.until(ExpectedConditions.elementToBeClickable(timeZoneDropdown)).click();
        CommonMethods.wait(1000);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(timeZoneAsAsiaKolkata)));
        CommonMethods.wait(2000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(timeZoneAsAsiaKolkata)).click();
        ExtentLogger.pass("Select TimeZone: Asia/Kolkata");
    }

    public void enterCameraDetailsForUplink(String camName, String camSerialNumber, String camMacAddress) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(camNameField)).sendKeys(camName);
        ExtentLogger.pass("Entered Camera Name: " + camName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cameraSerialNumberField)).sendKeys(camSerialNumber);
        ExtentLogger.pass("Entered Camera Serial Number: " + camSerialNumber);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cameraMacAddressField)).sendKeys(camMacAddress);
        ExtentLogger.pass("Entered Camera Mac Address: " + camMacAddress);
    }

    public void enterCameraDetailsForIPCam(String camName, String ipAddress, String httpPort, String RTSPPort) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(camNameField)).sendKeys(camName);
        ExtentLogger.pass("Entered Camera Name: " + camName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(ipAddressField)).sendKeys(ipAddress);
        ExtentLogger.pass("Entered Camera IP Address: " + ipAddress);

        wait.until(ExpectedConditions.visibilityOfElementLocated(httpPortField)).clear();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(httpPortField)).sendKeys(httpPort);
        ExtentLogger.pass("Entered Camera HTTP PORT: " + httpPort);

        wait.until(ExpectedConditions.visibilityOfElementLocated(RTSPPortField)).clear();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(RTSPPortField)).sendKeys(RTSPPort);
        ExtentLogger.pass("Entered Camera RTSP PORT: " + RTSPPort);
    }

    public void enterCameraUsernameAndPassword(String camUsername, String camPassword) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cameraUsernameIP)).sendKeys(camUsername);
        ExtentLogger.pass("Entered Camera Username: " + camUsername);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cameraPasswordIP)).sendKeys(camPassword);
        ExtentLogger.pass("Entered Camera Password: " + camPassword);
    }

    public void clickNextStepButton() {
        wait.until(ExpectedConditions.elementToBeClickable(nextStepButton)).click();
        CommonMethods.wait(1500);
        ExtentLogger.pass("Clicked Next Step Button");
    }

    public void selectPlanForCamera() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(planSelectAsNoPlan)));
        CommonMethods.wait(2000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(planSelectAsNoPlan)).click();
        ExtentLogger.pass("Select Plan: No Plan");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.elementToBeClickable(applyButton)));
        CommonMethods.wait(2000);
        wait.until(ExpectedConditions.elementToBeClickable(applyButton)).click();
        ExtentLogger.pass("Clicked On Apply Button");
    }

    public void verifyCameraFromCameraTable(String cameraToVerify) {
        try {
            boolean status = false;
            waitForElement.until(ExpectedConditions.visibilityOfElementLocated(paginationCount));
            String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();
            for (int i = 1; i <= Integer.parseInt(pageCount); i++) {
                CommonMethods.wait(1000);
                List<WebElement> camera = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cameraListFromTable));
                for (WebElement ele : camera) {
                    if (ele.getText().equals(cameraToVerify)) {
                        ExtentLogger.pass(cameraToVerify + " Camera is present in the Camera list");
                        status = true;
                        break;
                    }
                }
                if (i != Integer.parseInt(pageCount)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)));
                    CommonMethods.wait(1000);
                    WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(pagination_next));
                    nextBtn.click();
                    CommonMethods.wait(2000);
                }
            }
            if (!status) {
                ExtentLogger.fail(cameraToVerify + " Camera is not present in the Camera list");
            }
        } catch (Exception e) {
            boolean status = false;
            wait.until(ExpectedConditions.elementToBeClickable(cameraListFromTable));
            CommonMethods.wait(1000);
            List<WebElement> camera = driver.findElements(cameraListFromTable);
            for (WebElement ele : camera) {
                if (ele.getText().equals(cameraToVerify)) {
                    ExtentLogger.pass(cameraToVerify + " Camera is present in the Camera list");
                    status = true;
                    break;
                }
            }
            if (!status) {
                ExtentLogger.fail(cameraToVerify + " Camera is not present in the Camera list");
            }
        }
    }

    public void selectCameraForEditingFromCameraTable(String cameraToVerify) {
        try {
            boolean status = false;
            waitForElement.until(ExpectedConditions.visibilityOfElementLocated(paginationCount));
            String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();
            for (int i = 1; i <= Integer.parseInt(pageCount); i++) {
                wait.until(ExpectedConditions.elementToBeClickable(cameraListFromTable));
                CommonMethods.wait(1000);
                List<WebElement> camera = driver.findElements(cameraListFromTable);
                for (WebElement ele : camera) {
                    if (ele.getText().equals(cameraToVerify)) {
                        ExtentLogger.pass(cameraToVerify + " Camera is present in the Camera list");
                        By cameraActionButton = By.xpath("//table/tbody/tr/td[3]/div/span[text()='" + ele.getText() + "']/following::td[5]/button");
                        action.moveToElement(wait.until(ExpectedConditions.elementToBeClickable(cameraActionButton))).perform();
                        CommonMethods.wait(2000);
                        wait.until(ExpectedConditions.elementToBeClickable(cameraActionButton)).click();
                        By cameraSettings = By.xpath("//div[@dir='ltr']/div[3]");
                        wait.until(ExpectedConditions.elementToBeClickable(cameraSettings)).click();
                        status = true;
                        break;
                    }
                }
                if (i != Integer.parseInt(pageCount)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)));
                    CommonMethods.wait(1000);
                    WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(pagination_next));
                    nextBtn.click();
                    CommonMethods.wait(2000);
                }
            }
            if (!status) {
                ExtentLogger.fail(cameraToVerify + " Camera is not present in the Camera list");
            }
        } catch (Exception e) {

            boolean status = false;
            wait.until(ExpectedConditions.elementToBeClickable(cameraListFromTable));
            CommonMethods.wait(1000);
            List<WebElement> camera = driver.findElements(cameraListFromTable);
            for (WebElement ele : camera) {
                if (ele.getText().equals(cameraToVerify)) {
                    ExtentLogger.pass(cameraToVerify + " Camera is present in the Camera list");
                    By cameraActionButton = By.xpath("//table/tbody/tr/td[3]/div/span[text()='" + ele.getText() + "']/following::td[5]/button");
                    action.moveToElement(wait.until(ExpectedConditions.elementToBeClickable(cameraActionButton))).perform();
                    CommonMethods.wait(2000);
                    wait.until(ExpectedConditions.elementToBeClickable(cameraActionButton)).click();
                    By cameraSettings = By.xpath("//div[@dir='ltr']/div[3]");
                    wait.until(ExpectedConditions.elementToBeClickable(cameraSettings)).click();
                    status = true;
                    break;
                }
            }
            if (!status) {
                ExtentLogger.fail(cameraToVerify + " Camera is not present in the Camera list");
            }
        }
    }

    public void editCameraContent(String camEditedName) {
        wait.until(ExpectedConditions.elementToBeClickable(connectionTabButton)).click();
        ExtentLogger.pass("Opened Camera Edit Section");
        wait.until(ExpectedConditions.visibilityOfElementLocated(camNameField)).sendKeys(camEditedName);
        ExtentLogger.pass("Entered name: " + camEditedName);
    }

    public void clickEditCameraButton() {
        wait.until(ExpectedConditions.elementToBeClickable(editCameraButton)).click();
        ExtentLogger.pass("Clicked Edit Camera Button");
    }

    public void deleteCreatedCamera(String camName) {

        try {
            boolean status = false;
            waitForElement.until(ExpectedConditions.visibilityOfElementLocated(paginationCount));
            String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();
            for (int i = 1; i < Integer.parseInt(pageCount); i++) {
                wait.until(ExpectedConditions.elementToBeClickable(cameraListFromTable));
                CommonMethods.wait(1000);
                List<WebElement> camera = driver.findElements(cameraListFromTable);
                for (WebElement ele : camera) {
                    ExtentLogger.pass(camName + " Camera is present in the rules list");
                    By cameraActionButton = By.xpath("//table/tbody/tr/td[3]/div/span[text()='" + ele.getText() + "']/following::td[5]/button");
                    action.moveToElement(wait.until(ExpectedConditions.elementToBeClickable(cameraActionButton))).perform();
                    CommonMethods.wait(2000);
                    wait.until(ExpectedConditions.elementToBeClickable(cameraActionButton)).click();
                    ExtentLogger.pass("Clicked Camera Actions");
                    wait.until(ExpectedConditions.elementToBeClickable(cameraRemove)).click();
                    ExtentLogger.pass("Clicked Remove Button");
                    CommonMethods.wait(3000);
                    wait.until(ExpectedConditions.elementToBeClickable(confirmDeletion)).submit();
                    ExtentLogger.pass("Camera Deleted: " + camName);
                    CommonMethods.wait(1500);
                    status = true;
                    break;
                }
                if (i != Integer.parseInt(pageCount)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)));
                    CommonMethods.wait(1000);
                    WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(pagination_next));
                    nextBtn.click();
                    CommonMethods.wait(2000);
                }
            }
            if (!status) {
                ExtentLogger.fail(camName + " Camera is not present in the Camera list");
            }
        } catch (Exception e) {
            boolean status = false;
            wait.until(ExpectedConditions.elementToBeClickable(cameraListFromTable));
            CommonMethods.wait(1000);
            List<WebElement> camera = driver.findElements(cameraListFromTable);
            for (WebElement ele : camera) {
                if (ele.getText().equals(camName)) {
                    ExtentLogger.pass(camName + " Camera is present in the rules list");
                    By cameraActionButton = By.xpath("//table/tbody/tr/td[3]/div/span[text()='" + ele.getText() + "']/following::td[5]/button");
                    action.moveToElement(wait.until(ExpectedConditions.elementToBeClickable(cameraActionButton))).perform();
                    CommonMethods.wait(2000);
                    wait.until(ExpectedConditions.elementToBeClickable(cameraActionButton)).click();
                    ExtentLogger.pass("Clicked Camera Actions");
                    wait.until(ExpectedConditions.elementToBeClickable(cameraRemove)).click();
                    ExtentLogger.pass("Clicked Remove Button");
                    CommonMethods.wait(3000);
                    wait.until(ExpectedConditions.elementToBeClickable(confirmDeletion)).submit();
                    ExtentLogger.pass("Camera Deleted: " + camName);
                    CommonMethods.wait(1500);
                    status = true;
                    break;
                }
            }
            if (!status) {
                ExtentLogger.fail(camName + " Camera is not present in the Camera list");
            }
        }
    }

    public int getTotalCameras() {
        List<String> cameras = new ArrayList<>();
        try {
            waitForElement.until(ExpectedConditions.visibilityOfElementLocated(paginationCount));
            String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();
            for (int i = 1; i <= Integer.parseInt(pageCount); i++) {
                List<WebElement> currentPageCameras = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cameraListFromTable));
                CommonMethods.wait(1500);
                for (WebElement currentCamera : currentPageCameras) {
                    cameras.add(currentCamera.getText());
                }
                if (i != Integer.parseInt(pageCount)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)));
                    CommonMethods.wait(1000);
                    WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(pagination_next));
                    nextBtn.click();
                    CommonMethods.wait(2000);
                }
            }
        } catch (Exception e) {
            CommonMethods.wait(1000);
            List<WebElement> currentPageCameras = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cameraListFromTable));
            for (WebElement currentCamera : currentPageCameras) {
                cameras.add(currentCamera.getText());
            }
        }
        return cameras.size();
    }


    public int getOnlineCameras() {
        List<WebElement> cameras = new ArrayList<>();
        List<String> list = new ArrayList<>();
        try {
            waitForElement.until(ExpectedConditions.visibilityOfElementLocated(paginationCount));
            String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();
            for (int i = 1; i <= Integer.parseInt(pageCount); i++) {
                cameras = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(totalOnlineCameraFromTable));
                CommonMethods.wait(1500);
                for (WebElement camera : cameras) {
                    if (camera.getText().equals("online")) {
                        list.add(camera.getText());
                    }
                }
                if (i != Integer.parseInt(pageCount)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)));
                    CommonMethods.wait(1000);
                    WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(pagination_next));
                    nextBtn.click();
                    CommonMethods.wait(2000);
                }
            }
        } catch (Exception e) {
            CommonMethods.wait(1000);
            cameras = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(totalOnlineCameraFromTable));
            for (WebElement camera : cameras) {
                if (camera.getText().equals("online")) {
                    list.add(camera.getText());
                }
            }
        }
        return list.size();
    }

    public int getOfflineCameras() {
        List<WebElement> cameras = new ArrayList<>();
        List<String> list = new ArrayList<>();
        try {
            waitForElement.until(ExpectedConditions.visibilityOfElementLocated(paginationCount));
            String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();
            for (int i = 1; i <= Integer.parseInt(pageCount); i++) {
                cameras = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(totalOfflineCameraFromTable));
                CommonMethods.wait(1500);
                for (WebElement camera : cameras) {
                    if (camera.getText().equals("offline")) {
                        list.add(camera.getText());
                    }
                }
                if (i != Integer.parseInt(pageCount)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)));
                    CommonMethods.wait(1000);
                    WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(pagination_next));
                    nextBtn.click();
                    CommonMethods.wait(2000);
                }
            }
        } catch (Exception e) {
            CommonMethods.wait(1000);
            cameras = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(totalOfflineCameraFromTable));
            for (WebElement camera : cameras) {
                if (camera.getText().equals("offline")) {
                    list.add(camera.getText());
                }
            }
        }
        return list.size();
    }

    public int getCameraWithRecording() {
        List<WebElement> cameras = null;
        List<String> list = new ArrayList<>();
        try {
            waitForElement.until(ExpectedConditions.visibilityOfElementLocated(paginationCount));
            String pageCount = wait.until(ExpectedConditions.visibilityOfElementLocated(paginationCount)).getText();
            for (int i = 1; i <= Integer.parseInt(pageCount); i++) {
                cameras = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(totalCameraWithRecording));
                CommonMethods.wait(1500);
                for (WebElement camera : cameras) {
                    if (camera.getText().equals("Yes")) {
                        list.add(camera.getText());
                    }
                }
                if (i != Integer.parseInt(pageCount)) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wait.until(ExpectedConditions.visibilityOfElementLocated(pagination_next)));
                    CommonMethods.wait(1000);
                    WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(pagination_next));
                    nextBtn.click();
                    CommonMethods.wait(2000);
                }
            }
        } catch (Exception e) {
            CommonMethods.wait(1000);
            cameras = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(totalCameraWithRecording));
            for (WebElement camera : cameras) {
                if (camera.getText().equals("Yes")) {
                    list.add(camera.getText());
                }
            }
        }
        return list.size();
    }
}