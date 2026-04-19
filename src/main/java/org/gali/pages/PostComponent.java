package org.gali.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PostComponent extends BasePage {

    @FindBy(css = ".like")
    private WebElement likeButton;

    @FindBy(css = "div.post-img")
    @CacheLookup
    private WebElement postResult;

    public PostComponent(WebDriver driver) {
        super(driver);
    }

    public void waitUntilNotLiked() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> !likeButton.getAttribute("class").contains("liked"));
    }

    public void waitUntilLiked() {
        waitUntilAttributeContains(likeButton, "class", "liked");
    }

    public void setLiked(boolean shouldBeLiked) {
        if(isLiked() != shouldBeLiked) {
            likeButton.click();

            if(shouldBeLiked){
                waitUntilLiked();
            }else {
                waitUntilNotLiked();
            }
        }
    }

    public boolean isLiked(){
        return likeButton.getAttribute("class").contains("liked");
    }

    public void clickPostImage() {
        waitAndVisible(postResult).click();
    }


}
