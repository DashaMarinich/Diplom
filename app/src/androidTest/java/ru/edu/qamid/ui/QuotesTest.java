package ru.edu.qamid.ui;


import androidx.test.filters.LargeTest;

import org.junit.Test;
import org.junit.runner.RunWith;

import io.qameta.allure.android.runners.AllureAndroidJUnit4;
import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Epic;
import io.qameta.allure.kotlin.junit4.DisplayName;
import pageobjects.AuthorizationScreen;
import pageobjects.QuotesScreen;

@LargeTest
@RunWith(AllureAndroidJUnit4.class)
@Epic("Раздел Цитаты")
public class QuotesTest extends TestBase{

    private final AuthorizationScreen authorizationScreen = new AuthorizationScreen();
    private final QuotesScreen quotesScreen = new QuotesScreen();


    @Test
    @DisplayName("Открытие страницы с цитатами ID 6")
    @Description("Авторизация и переход на вклдку цитаты, с проверкой заголовка")
    public void quotesTest() {
        authorizationScreen.enterLogin(login, password);
        //нажимаем на переход во вкладку цитаты
        quotesScreen.openQuotes();
//        открывается страница с цитатами проверяем заголовок
        quotesScreen.checkTitle("Love is all");


    }

    @Test
    @DisplayName("Раскрытие цитаты ID 7")
    @Description("Авторизация, переходим в цитаты, разворачиваем первую цитату и проверяем по автору")
    public void expandQuoteTest() {
        authorizationScreen.enterLogin(login, password);
        //переходим в цитаты
        quotesScreen.openQuotes();
        //нажимаем на первую цитату
        quotesScreen.clickFirstQuote();
//        проверяем по тексту (не полностью)
        quotesScreen.checkAuthorQuote("Юля Капис, волонтер");


    }
}

