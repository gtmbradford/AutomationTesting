package org.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    private WebDriver driver;

    //By Locators

    private  By emailInputLocator = By.name("email");
    private By passwordInputLocator = By.name("password");
    private By loginButtonLocator = By.xpath("//input[@type='submit']");
    private By forgottonPasswordLinkLocator = By.linkText("Forgotten Password");
    private By logoutLinkLocator = By.linkText("Logout");

    public LoginPage(WebDriver driver)
    {
        this.driver= driver;

    }

    //Page Methods/Actions


    public void enterEmail(String email) {
        WebElement emailinput = driver.findElement(emailInputLocator);
        emailinput.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement passwordinput = driver.findElement(passwordInputLocator);
        passwordinput.sendKeys(password);
    }

    public void clickLoginButton() {
        WebElement loginButton = driver.findElement(loginButtonLocator);
        loginButton.click();
    }

    public void clickForgottenPasswordLink() {
        WebElement forgottenPassword = driver.findElement(forgottonPasswordLinkLocator);
        forgottenPassword.click();
    }


    public boolean checkForgotpasswordlink() {
        return driver.findElement(forgottonPasswordLinkLocator).isDisplayed();
    }

    public boolean checkLogoutlink() {
        return driver.findElement(logoutLinkLocator).isDisplayed();
    }


    public void login(String email, String password){
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public String getForgotPasswordPageUrl()
    {
        String forgotPasswordPageUrl = driver.getCurrentUrl();

        return forgotPasswordPageUrl;
    }
}


