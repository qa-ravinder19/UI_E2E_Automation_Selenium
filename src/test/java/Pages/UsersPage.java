package Pages;

import ExtentReporter.ExtentLogger;
import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import java.util.List;

public class UsersPage extends BaseClass {
    By addUserButton = By.xpath("//button/span[text()='Add User']");
    By firstNameInputField = By.xpath("//input[@name='firstName']");
    By lastNameInputField = By.xpath("//input[@name='lastName']");
    By emailInputField = By.xpath("//input[@name='email']");
    By createUserButton = By.xpath("//button[text()='Create user']");
    By userCreatedSuccessMessagePopup = By.xpath("//div[text()='User was created successfully']");
    By userEmailVerificationPopupHeading = By.xpath("//h2");
    By userEmailVerificationPopupclose = By.xpath("//h2/button");
    By closeUserCreatePopupIcon = By.xpath("//h2[text()='Add new user']//following::button[1]");
    By userTable = By.xpath("//table/tbody/tr[1]/td/div/button");
    By usersNameList = By.xpath("//table/tbody/tr/td[1]/div");
    By usersTablePagination = By.xpath("//nav[@role='navigation']/ul");
    By lastTableSetPaginationCount = By.xpath("//nav[@role='navigation']/ul/li/a[@aria-label='Go to next page']//preceding::li[1]/a");
    By usersTablePaginationNextButton = By.xpath("//nav[@role='navigation']/ul/li/a[@aria-label='Go to next page']");
    By searchfield = By.xpath("//input[@placeholder='Enter user name']");
    By editButton =  By.xpath("//table/tbody/tr[1]/td/div/button[1]");
    By deleteButton = By.xpath("//table/tbody/tr[1]/td/div/button[2]");
    By userRoleDropdown = By.xpath("//label[text()='User role']/following::button[1]");
    By updateButton = By.xpath("//button[text()='Update user']");
    By getFirstName = By.xpath("//label[text()='First name']/following::input[1]");
    By getUserRole = By.xpath("//label[text()='User role']/following::span[1]");

   String selectUserRole = "//div/span[text()='%s']";

    public void clickAddUserButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addUserButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(firstNameInputField));
        ExtentLogger.pass("Clicked the add new user button");
    }

    public void enterUserFirstName(String firstName) {
        wait.until(ExpectedConditions.elementToBeClickable(firstNameInputField)).clear();
        driver.findElement(firstNameInputField).sendKeys(firstName);
        ExtentLogger.pass("Entered first name as: " + firstName);
    }

    public void enterUserLastName(String lastName) {
        wait.until(ExpectedConditions.elementToBeClickable(lastNameInputField)).clear();
        driver.findElement(lastNameInputField).sendKeys(lastName);
        ExtentLogger.pass("Entered last name as: " + lastName);
    }

    public void enterUserEmail(String email) {
        wait.until(ExpectedConditions.elementToBeClickable(emailInputField)).clear();
        driver.findElement(emailInputField).sendKeys(email);
        ExtentLogger.pass("Entered email as: " + email);
    }

    public void clickCreateUserButton() {
        wait.until(ExpectedConditions.elementToBeClickable(createUserButton)).click();
        ExtentLogger.pass("Clicked the create new user button");
        CommonMethods.wait(1500);
        String message = wait.until(ExpectedConditions.visibilityOfElementLocated(userEmailVerificationPopupHeading)).getText();
        wait.until(ExpectedConditions.elementToBeClickable(userEmailVerificationPopupclose)).click();
        if(message.contains("was created successfully"))
        {
            ExtentLogger.pass(message);
        }
    }

    public void closeTheCreateUserButton() {
        wait.until(ExpectedConditions.elementToBeClickable(closeUserCreatePopupIcon)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addUserButton));
        ExtentLogger.pass("Closed the add user popup");
    }

    public void verifyUserFromUsersTale(String userToVerify) {
        boolean status = false;
        wait.until(ExpectedConditions.elementToBeClickable(userTable));
        try {
            CommonMethods.wait(1000);
            //Get the users table pagination count.
            waitForElement.until(ExpectedConditions.visibilityOfElementLocated(usersTablePagination));
            String paginationCount = driver.findElement(lastTableSetPaginationCount).getText();
            int loopCount = Integer.parseInt(paginationCount);
            //Set a loop for the pages count.
            for (int i = 1; i <= loopCount; i++) {
                CommonMethods.wait(1000);
                //Store the webelements of the page in a list
                List<WebElement> users = driver.findElements(usersNameList);
                //Iterate through each element of the list
                for (WebElement ele : users) {
                    if (ele.getText().contains(userToVerify)) {
                        ExtentLogger.pass(userToVerify + " user is present in the users list");
                        status = true;
                        break;
                    }
                }
                if (status) {
                    break;
                }
                //Click the next button if the desired value is not on the current page.
                wait.until(ExpectedConditions.elementToBeClickable(usersTablePaginationNextButton)).click();
                CommonMethods.wait(2000);
            }
        } catch (Exception ex) {
            List<WebElement> users = driver.findElements(usersNameList);
            for (WebElement ele : users) {
                if (ele.getText().contains(userToVerify)) {
                    ExtentLogger.pass(userToVerify + " user is present in the users list");
                    status = true;
                    break;
                }
            }
        }
        if (!status) {
            ExtentLogger.fail(userToVerify + " user not found in the users table");
            Assert.fail(userToVerify + " user not found in the users table");
        }
    }

    public void searchUser(String firstName){
        driver.navigate().refresh();
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(searchfield));
        element.clear();
        element.sendKeys(firstName, Keys.ENTER);
        ExtentLogger.pass("Search the created user by firstname");
        CommonMethods.wait(2000);
    }

    public void clickOnEditButton(){
        wait.until(ExpectedConditions.elementToBeClickable(editButton)).click();
        CommonMethods.wait(1000);
    }

    public void enterUserRole(String role){
        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(String.format(selectUserRole, role)))).click();
        CommonMethods.wait(1000);
        ExtentLogger.pass("Select the role for the user");
    }

    public void updateUser(){
        wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
        CommonMethods.wait(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='User was updated successfully']")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[text()='User was updated successfully']")));
        ExtentLogger.pass("User updated Successfully");
    }

    public void deleteUser(){
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
        CommonMethods.wait(1000);
        driver.switchTo().alert().accept();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='User was deleted successfully']")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[text()='User was deleted successfully']")));
        ExtentLogger.pass("User deleted successfully.");
    }

    public void verifyTheUpdatedDetails(String firstName,String role){
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(getFirstName));
        String q= ele.getAttribute("value");
        if(q.contains(firstName)){
            ExtentLogger.pass("Firstname-" + firstName + "updated successfully");
           WebElement userRole= wait.until(ExpectedConditions.elementToBeClickable(getUserRole));
           String a=userRole.getText();
           Assert.assertTrue(a.equalsIgnoreCase(role));
           ExtentLogger.pass("Role-" + role + "updated successfully");
           wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Cancel']"))).click();
           CommonMethods.wait(1000);
        }
        else {
            ExtentLogger.fail("FirstName is not updated");
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Cancel']"))).click();
            CommonMethods.wait(1000);
        }
    }
}