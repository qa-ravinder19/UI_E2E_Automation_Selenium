package TestCases.UsersModule;

import Helpers.CommonMethods;
import Pages.Config.BaseClass;
import Pages.Config.Properties;
import org.testng.annotations.Test;

public class TC01_CreateUser extends BaseClass {
    String testUserFirstName = "test_" + CommonMethods.getTimestamp_hh_mm_ss();
    String testUserLastName = "qa";
    String testUserEmail = "test_" + CommonMethods.getTimestamp_hh_mm_ss() + "@gmail.com";
    String updatedFirstName= "QA_" + CommonMethods.getTimestamp_hh_mm_ss();
    String userRole = "auditor";

    @Test(priority = 1, description = "Create user and verify it from Users table")
    public void createUserTest() {
        pageFactory.getLoginPage().loginWithValidCredentials(Properties.userEmail, Properties.userPassword);
        pageFactory.getSidebarMenu().navigateToUsersPageFromSidemenu();
        pageFactory.getUsersPage().clickAddUserButton();
        pageFactory.getUsersPage().enterUserFirstName(testUserFirstName);
        pageFactory.getUsersPage().enterUserLastName(testUserLastName);
        pageFactory.getUsersPage().enterUserEmail(testUserEmail);
        pageFactory.getUsersPage().clickCreateUserButton();
        pageFactory.getUsersPage().verifyUserFromUsersTale(testUserFirstName);

    }

    @Test(priority = 2,description = "Search and update the created user")
    public void editTheCreatedUser(){
        pageFactory.getUsersPage().searchUser(testUserFirstName);
        pageFactory.getUsersPage().clickOnEditButton();
        pageFactory.getUsersPage().enterUserFirstName(updatedFirstName);
        pageFactory.getUsersPage().enterUserRole(userRole);
        pageFactory.getUsersPage().updateUser();
        pageFactory.getUsersPage().searchUser(updatedFirstName);
        pageFactory.getUsersPage().clickOnEditButton();
        pageFactory.getUsersPage().verifyTheUpdatedDetails(updatedFirstName,userRole);
    }

    @Test(priority = 3,description = "Search and delete the created user")
    public void deleteUser(){
        pageFactory.getUsersPage().searchUser(updatedFirstName);
        pageFactory.getUsersPage().deleteUser();
    }

}
