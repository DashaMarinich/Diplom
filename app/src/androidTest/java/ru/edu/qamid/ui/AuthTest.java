package ru.edu.qamid.ui;


import androidx.test.filters.LargeTest;

import org.junit.Test;
import org.junit.runner.RunWith;

import io.qameta.allure.android.runners.AllureAndroidJUnit4;
import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Epic;
import io.qameta.allure.kotlin.junit4.DisplayName;
import pageobjects.AuthorizationScreen;
import pageobjects.MainScreen;
import pageobjects.NewsScreen;
import pageobjects.QuotesScreen;

@LargeTest
@RunWith(AllureAndroidJUnit4.class)
@Epic("Авторизация")
public class AuthTest extends TestBase{

    private final AuthorizationScreen authorizationScreen = new AuthorizationScreen();
    private final MainScreen mainScreen = new MainScreen();
    private final NewsScreen newsScreen = new NewsScreen();
    private final QuotesScreen quotesScreen = new QuotesScreen();



    @Test
    @DisplayName("Авторизация валидные данные ID 1")
    @Description("Вводим валидные логин и пароль, проверяем вход по заголовку главной страницы All news")
    public void authorizationTest() {
//вход
        authorizationScreen.enterLogin(login, password);
//        проверка по тексту на главной странице после входа
        authorizationScreen.checkTextAllNews("ALL NEWS");



    }

    @Test
    @DisplayName("Выход из личного кабинета ID 2")
    @Description("Вводим валидные логин и пароль, нажимаем выход и проверяем по ID кнопки Sign in")
    public void exitTest() {

        authorizationScreen.enterLogin(login, password);
        mainScreen.logOut();

    }


    @Test
    @DisplayName("Авторизация не валидный логин ID 3")
    @Description("Вводим не валидный логин и валидный пароль, проверяем всплывающее окно об ошибке")
    public void invalidLoginTest() {
        ToastCatcher.begin();
        authorizationScreen.enterInvalidLogin(invalidLogin, password);
        ToastCatcher.assertToastShown("Something went wrong. Try again later.", 5000);
    }

    @Test
    @DisplayName("Авторизация не валидный пароль ID 4")
    @Description("Вводим валидный логин, не валидный пароль, проверяем всплывающее окно об ошибке")
    public void invalidPasswordTest(){
        ToastCatcher.begin();
        authorizationScreen.enterInvalidPassword(login, invalidPassword);
        ToastCatcher.assertToastShown("Something went wrong. Try again later.", 5000);
    }

    @Test
    @DisplayName("Авторизация пустые поля логина и пароля ID 5")
    @Description("Нажимаем на кнопку входа Sign me и проверяем всплывающее окно об ошибке")
    public void emptyLoginPasswordFieldTest(){
        ToastCatcher.begin();
        authorizationScreen.clickEnter();
        ToastCatcher.assertToastShown("Login and password cannot be empty", 5000);
    }

    @Test
    @DisplayName("Переход между вкладками ID 22")
    @Description("Авторизуемся, проверяем переход между вкладками News, Main и Цитаты")
    public void tabsTest() {
        authorizationScreen.enterLogin(login, password);
//        нажимаем на меню
        newsScreen.clickMenuButton();
//        переходим во вкладку news
        newsScreen.clickPageTitle("News");
//        проверка по тексту
        mainScreen.checkTitlePage("News");
//        нажимаем на меню
        newsScreen.clickMenuButton();
//        выбираем вкладку main
        newsScreen.clickPageTitle("Main");
//        проверяем по all news по ID
        authorizationScreen.checkTextAllNews("ALL NEWS");
//        переходим в цитаты
        quotesScreen.openQuotes();
//        проверяем по ID иконки Love is all
        quotesScreen.checkTitle("Love is all");

    }
}

