package ru.practicum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private WebDriver driver;

    private By questionLocator = By.cssSelector(".accordion__heading");
    private By answerLocator = By.cssSelector(".accordion__panel");
    private By topOrderButton = By.cssSelector(".Button_Button__ra12g");
    private By bottomOrderButton = By.cssSelector(".Button_Button__ra12g.Button_Middle__1CSJM");
   private By cookieButton = By.xpath("//*[@id='rcc-confirm-button']");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickСookieButton() {

        WebElement button = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(cookieButton));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }

    public void clickOrderButtonTop() {
        driver.findElement(topOrderButton).click();
    }

    public void clickOrderButtonBottom() {
        WebElement buttonBottom = driver.findElement(bottomOrderButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", buttonBottom);
        buttonBottom.click();
    }

    public void openMainPage() {
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    public void clickQuestion(int index) {

        WebElement question = driver.findElements(questionLocator).get(index);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", question);
        question.click();
    }

    public String getText(int index) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        WebElement answer = wait.until(
                ExpectedConditions.visibilityOf(driver.findElements(answerLocator).get(index))
        );
        return answer.getText();
    }


}
