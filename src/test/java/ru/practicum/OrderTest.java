package ru.practicum;


import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.practicum.pages.MainPage;
import ru.practicum.pages.OrderPage;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)

public class OrderTest {

    @Rule
    public DriverFactory driverFactory = new DriverFactory();

    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metro;
    private final String phoneNumber;
    private final String date;


    public OrderTest(String firstName, String lastName, String address,
                            String metro, String phoneNumber, String date) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metro = metro;
        this.phoneNumber = phoneNumber;
        this.date = date;

    }

    @Parameterized.Parameters
    public static Object[][] getTestData() {
        return new Object[][] {
                {"Иван", "Иванов", "Москва, ул. Барклая, 1", "Черкизовская", "89999999999", "15.07.2025"},
                {"Петр", "Петров", "Москва, ул. Производственная, 12", "Арбатская", "89888888888", "21.05.2025"},
        };
    }
    @Test
    public void testOrderFromTopButton() {
        driverFactory.getDriver().get("https://qa-scooter.praktikum-services.ru/");
        MainPage mainPage = new MainPage(driverFactory.getDriver());
        mainPage.clickСookieButton();
        mainPage.clickOrderButtonTop();

        OrderPage orderPage = new OrderPage(driverFactory.getDriver());
        orderPage.fillFirstForm(firstName, lastName, address, metro, phoneNumber);
        orderPage.fillSecondForm(date);

        assertTrue(orderPage.isOrderSuccess());
    }

    @Test
    public void testOrderFromBottomButton() {
        driverFactory.getDriver().get("https://qa-scooter.praktikum-services.ru/");
        MainPage mainPage = new MainPage(driverFactory.getDriver());
        mainPage.clickСookieButton();
        mainPage.clickOrderButtonBottom();

        OrderPage orderPage = new OrderPage(driverFactory.getDriver());
        orderPage.fillFirstForm(firstName, lastName, address, metro, phoneNumber);
        orderPage.fillSecondForm(date);

        assertTrue(orderPage.isOrderSuccess());
    }


}
