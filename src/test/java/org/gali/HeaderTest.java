package org.gali;

import org.gali.pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

public class HeaderTest extends BaseTest{
    private static final String USERNAME = "galenchii";
    private static final String PASSWORD = "123456789";

    HeaderPage headerPage;
    LoginPage loginPage;
    PostComponent postComponent;
    PostModal createPostModal;
    ProfilePage profilePage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
        loginPage.navigateToPage();
        loginPage.loginUser(USERNAME,PASSWORD);

        headerPage = new HeaderPage(driver);
        postComponent = new PostComponent(driver);
        createPostModal = new PostModal(driver);
        profilePage = new ProfilePage(driver);
    }

    @Test(groups = "smoke")
    public void testUserCanSearchByUsername() throws InterruptedException {
        headerPage.openUserProfile("LaggerTM");

        postComponent = new PostComponent(driver);
        postComponent.clickPostImage();

        postComponent.setLiked(true);
        Assert.assertTrue(postComponent.isLiked()); // post should be like

        postComponent.setLiked(false);
        Assert.assertFalse(postComponent.isLiked()); // post be not lik
    }

    @Test(groups = "smoke")
    public void testUserCanCreatePost() throws InterruptedException {
        headerPage.clickProfilePage();
        int postBefore = profilePage.getPostsCount();
        String filePath = Paths.get("src/test/java/resources/images/cat.jpg")
                .toAbsolutePath()
                .toString();

        headerPage.clickNewPost();

        createPostModal.createPost(filePath, "My cat");
        createPostModal.waitUntilPostModalClosed();

        profilePage.waitUntilPostsIncrease(postBefore + 1);
        Assert.assertEquals(profilePage.getPostsCount(), postBefore + 1);

    }
}
