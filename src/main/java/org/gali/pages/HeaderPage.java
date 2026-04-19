package org.gali.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class HeaderPage extends BasePage {

    @FindBy(css = "#nav-link-home")
    @CacheLookup
    private WebElement homeButton;

    @FindBy(css = "#nav-link-profile")
    @CacheLookup
    private WebElement profileButton;

    @FindBy(css = "#nav-link-new-post")
    @CacheLookup
    private WebElement newPostButton;

   @FindBy(css = "#search-bar")
    private WebElement searchField;

    private final By dropdownLocator = By.cssSelector(".dropdown-search");

    protected static final String HOME_URL = "/posts/all";

    public HeaderPage(WebDriver driver) {
        super(driver);
    }

    public String getPageUrl() {
        return BASE_URL + HOME_URL;
    }

    public void clickProfilePage() {
        click(profileButton);
    }

    public void clickNewPost() {
        click(newPostButton);
    }

    public void openUserProfile(String username)  {
        waitAndVisible(searchField).clear();
        searchField.sendKeys(username);

        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownLocator));
        By userLocator = By.xpath("//a[contains(@class,'post-user') and contains(.,'" + username + "')]");
        wait.until(ExpectedConditions.elementToBeClickable(userLocator)).click();

    }

    public void waitAndVisibleURL() {
        waitForUrlToLoad(BASE_URL + HOME_URL);
    }

    public boolean isUserLoggedIn() {
        return waitAndVisible(homeButton).isDisplayed()
               && waitAndVisible(profileButton).isDisplayed()
               && waitAndVisible(newPostButton).isDisplayed()
               && waitAndVisible(searchField).isDisplayed();
    }
}
