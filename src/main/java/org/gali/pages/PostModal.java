package org.gali.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PostModal extends BasePage {

    @FindBy(css = "input[type='file']")
    private WebElement uploadInput;

    @FindBy(css = "input[formcontrolname='caption']")
    private WebElement captionField;

    @FindBy(css = "#create-post")
    private WebElement submitButton;

    @FindBy(css = "app-create-post")
    private WebElement createPostModal;

    public PostModal(WebDriver driver) {
        super(driver);
    }

    private void uploadImage(String filePath){
        uploadInput.sendKeys(filePath);
    }

    private void enterCaption(String caption){
        captionField.clear();
        captionField.sendKeys(caption);
    }

    private void clickSubmitButton() {
        click(submitButton);
    }

    public void createPost(String filePath, String caption) {
        uploadImage(filePath);
        enterCaption(caption);
        clickSubmitButton();
    }

    public void waitUntilPostModalClosed() {
        waitUntilInvisible(createPostModal);
    }

}
