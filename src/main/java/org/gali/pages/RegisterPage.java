package org.gali.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {

    @FindBy(css = "input[formcontrolname='username']")
    @CacheLookup
    private WebElement usernameField;

    @FindBy(css = "input[formcontrolname='email']")
    @CacheLookup
    private WebElement emailField;

    @FindBy(css = "input[formcontrolname='password']")
    @CacheLookup
    private WebElement passwordField;

    @FindBy(css = "input[formcontrolname='confirmPassword']")
    @CacheLookup
    private WebElement confirmPassword;

    @FindBy(css = "#sign-in-button")
    @CacheLookup
    private WebElement signInButton;

    @FindBy(css= "h4.text-center")
    @CacheLookup
    private WebElement signUpLabel;

    private static final String USERNAME_INPUT = "//input[@formcontrolname='username']";
    private static final String PASSWORD_INPUT = "//input[@formcontrolname='password']";

    private static final String REQUIRED_ERROR = "This field is required!";
    private static final String MIN_USERNAME_ERROR = "Minimum 2 characters !";
    private static final String MAX_USERNAME_ERROR = "Maximum 20 characters!";
    private static final String MIN_PASSWORD_ERROR = "Minimum 6 characters !";
    private static final String MAX_PASSWORD_ERROR = "Maximum 20 characters!";
    private static final String MISMATCH_PASSWORD_ERROR = "Maximum 20 characters!";

    @FindBy(xpath = USERNAME_INPUT + "/following-sibling::span[contains(text(),'" + REQUIRED_ERROR + "')]")
    private WebElement usernameRequiredErrorMessage;

    @FindBy(xpath = USERNAME_INPUT + "/following-sibling::span[contains(text(),'" + MIN_USERNAME_ERROR + "')]")
    private WebElement usernameTooShortErrorMessage;

    @FindBy(xpath = USERNAME_INPUT + "/following-sibling::span[contains(text(),'" + MAX_USERNAME_ERROR + "')]")
    private WebElement usernameTooLongErrorMessage;

    @FindBy(xpath = PASSWORD_INPUT + "/following-sibling::span[contains(text(),'" + MIN_PASSWORD_ERROR + "')]")
    private WebElement passwordTooShortErrorMessage;

    @FindBy(xpath = PASSWORD_INPUT + "/following-sibling::span[contains(text(),'" + MAX_PASSWORD_ERROR + "')]")
    private WebElement passwordTooLongErrorMessage;

    @FindBy(xpath = PASSWORD_INPUT + "/following-sibling::span[contains(text(),'" + MISMATCH_PASSWORD_ERROR + "')]")
    private WebElement passwordMissMatchErrorMessage;

    private static final String REGISTER_URL = "/users/register";

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToPage(){
        navigateTo(REGISTER_URL);
    }

    public String getRequiredUsernameErrorMessage() {
       return waitAndVisible(usernameRequiredErrorMessage).getText();
    }

    public String getTooShortUsernameErrorMessage(){
        return usernameTooShortErrorMessage.getText();
    }

    public String getTooLongUsernameErrorMessage(){
        return usernameTooLongErrorMessage.getText();
    }

    public String getShortPasswordErrorMessage(){
        return passwordTooShortErrorMessage.getText();
    }

    public String getLongPasswordErrorMessage(){
        return passwordTooLongErrorMessage.getText();
    }

    public String getMissMatchErrorMessage(){
      return waitAndVisible(passwordMissMatchErrorMessage).getText();
    }

    public String getCurrentUrl(){
        return BASE_URL + REGISTER_URL;
    }

    public void enterUsername(String username) {
        typeText(usernameField,username);
    }

    public void enterEmail(String email) {
        typeText(emailField,email);
    }

    public void enterPassword(String password) {
        typeText(passwordField,password);
    }

    public void enterConfirmPassword(String password) {
        typeText(confirmPassword,password);
    }

    public void clickSignInButton() {
        click(signInButton);
    }

    public boolean isPageOpened(){
        return isElementPresent(usernameField) && getCurrentUrl().contains(REGISTER_URL);
    }

    public boolean isSignUpLabelDisplayed(){
        return isElementPresent(signUpLabel);
    }

    public void registerUser(String username, String email, String password, String confirmPassword) {
        enterUsername(username);
        enterPassword(password);
        enterEmail(email);
        enterConfirmPassword(confirmPassword);
        clickSignInButton();
    }

}
