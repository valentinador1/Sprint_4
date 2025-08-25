package ru.practicum.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderPage {

    private WebDriver driver;
    private WebDriverWait wait;

    //форма заказа
    private By nameField = By.xpath(".//input[@placeholder='* Имя']");
    private By lastNameField = By.xpath(".//input[@placeholder='* Фамилия']");
    private By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");

    private By metroField = By.xpath(".//input[@placeholder='* Станция метро']");
    private By phoneNumberField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");

    //кнопка Далее
    private By nextButton = By.xpath(".//button[normalize-space()='Далее']");

    //дата доставки
    private By dateField = By.xpath(".//input[@placeholder='* Когда привезти самокат']");

    //срок аренды
    private By rentalPeriod = By.className("Dropdown-placeholder");

    //вариант из выпадающего списка
    private By rentPeriodOption = By.xpath("//div[@class='Dropdown-option' and text()='сутки']");

    //выбор цвета самоката
    private By colorCheckboxBlack = By.id("black");

    //кнопка заказать
    private By orderButton = By.xpath("//div[contains(@class,'Order_Content__bmtHS')]//button[normalize-space()='Заказать']");

    //окно подтверждения заказа
    private By confirmPopup = By.cssSelector(".Order_Modal__YZ-d3");

    //подтверждение заказа
    private By confirmButton = By.xpath("//button[normalize-space()='Да']");

    //окно об успешном заказе
    private By successfulOrder = By.xpath("//div[contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void inputMetroStation(String metro) { //Метод для выбора станции метро
        driver.findElement(metroField).click();
        driver.findElement(metroField).sendKeys(metro);
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(text(), '" + metro + "')]")));
        driver.findElement(By.xpath("//div[contains(text(), '" + metro + "')]")).click();
    }



    public void clickConfirmButton() {

        new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(ExpectedConditions.visibilityOfElementLocated(confirmPopup));

        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(confirmButton));

        wait.until(ExpectedConditions.elementToBeClickable(element));
        //((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();

    }

    public void fillFirstForm(String firstName, String lastName, String address, String metro, String phoneNumber) {
        driver.findElement(nameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(addressField).sendKeys(address);
        inputMetroStation(metro);
        driver.findElement(phoneNumberField).sendKeys(phoneNumber);
        driver.findElement(nextButton).click();
//
    }

    public void fillSecondForm(String date) {
        driver.findElement(dateField).sendKeys(date + Keys.ENTER);
        driver.findElement(rentalPeriod).click();
        driver.findElement(rentPeriodOption).click();
        driver.findElement(colorCheckboxBlack).click();
        driver.findElement(orderButton).click();
        clickConfirmButton();
    }

    public boolean isOrderSuccess() {
        String expectedText = "Заказ оформлен";


        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'" + expectedText + "')]")
                ));

        return element.isDisplayed();
        //new WebDriverWait(driver, Duration.ofSeconds(15))
                //.until(ExpectedConditions.visibilityOfElementLocated(successfulOrder));
        //return driver.findElement(successfulOrder).isDisplayed();
    }
}
