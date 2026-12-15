package ru.edu.qamid.ui;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.filters.LargeTest;

import org.junit.Test;
import org.junit.runner.RunWith;

import io.qameta.allure.android.runners.AllureAndroidJUnit4;
import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Epic;
import io.qameta.allure.kotlin.junit4.DisplayName;
import pageobjects.AuthorizationScreen;
import pageobjects.NewsScreen;
import pageobjects.QuotesScreen;

@LargeTest
@RunWith(AllureAndroidJUnit4.class)
@Epic("Раздел Новости")
public class NewsTest extends TestBase {
    private final AuthorizationScreen authorizationScreen = new AuthorizationScreen();
    private final NewsScreen newsScreen = new NewsScreen();
    private final QuotesScreen quotesScreen = new QuotesScreen();

    @Test
    @DisplayName("Отображение списка новостей ID 8")
    @Description("Авторизация, переходим во вкладку All news, проверяем открытие страницы по тексту News")
    public void mainNewsTest() {
        authorizationScreen.enterLogin(login, password);
        //нажимаем на all news
        newsScreen.mainScreenNews();
//проверяем, что открылась страница с новостями
        onView(withText("News")).check(matches(isDisplayed()));

    }

    @Test
    @DisplayName("Добавление новостей ID 10")
    @Description("Авторизация, переходи во влкдаку All news, добавляем новость, сохраняем, переходим в News, проверяем первую новость по тексту ")
    public void addNewsTest() {
        authorizationScreen.enterLogin(login, password);
//переходим в all news
        newsScreen.mainScreenNews();
//нажимаем добавить кнопка "карандаш"
        newsScreen.clickPencil();
//нажимаем на кнопкку "плюс"
        newsScreen.clickAddNewsButton();
//нажимаем на кнопку развернуть список категории
        newsScreen.openNewsCategory();
//выбрать категорию день рождения
        newsScreen.selectCategory("Объявление");
//нажимаем на дату
        newsScreen.clickDateNews();
//ОК
        newsScreen.clickOkButton("OK");
//нажимаем на время
        newsScreen.clickTimeNews();
//ОК
        newsScreen.clickOkButton("OK");
//заполняем описание
        newsScreen.addDescriptionNews("Test123");
//нажмаем сохранить
        newsScreen.clickSaveNews();
        //        нажимаем на меню
        newsScreen.clickMenuButton();
//        переходим во вкладку news
        newsScreen.clickPageTitle("News");
        //нажимаем развернуть
        newsScreen.expandNewsItem(0);
//        проверка по первой карточке
        newsScreen.checkNewsTitle(0, "Test123");

}

    @Test
    @DisplayName("Редактирование новостей ID 11")
    @Description("Авторизация, переходим во вкладку All news, редактируем описание новости, проверяем по тексту")
    public void editNewsTest() {
        authorizationScreen.enterLogin(login, password);
//переходим в all news
        newsScreen.mainScreenNews();
//нажимаем добавить кнопка "карандаш"
        newsScreen.clickPencil();
//нажимаем на редактировать новость
        newsScreen.clickEditNewsButton(0);
//заменяем описание
        newsScreen.addDescriptionNews("Edit Test");
//нажимаем сохранить
        newsScreen.clickSaveNews();
//нажимаем развернуть
        newsScreen.expandNewsItem(0);
//проверка по первой карточке
        newsScreen.checkNewsTitle(0, "Edit Test");

}


    @Test
    @DisplayName("Сортировка новостей ID 18")
    @Description("Авторизация, переходим во вкладку All news, проверяем кликабельность кнопки сортировка")
    public void sortNewsTest() {
        authorizationScreen.enterLogin(login, password);
//переходим в all news
        newsScreen.mainScreenNews();
// проверяем кликабельность
        newsScreen.checkSortButtonClickable();

    }
//приложение перестало показывать на главной странице новости,
// страница пустаю даже если добавть новсть сначала
    @Test
    @DisplayName("Фильтр новостей ID 19")
    @Description("Авторизация, переходим во вкладку All news, нажимаем на фильтр, выбираем категорию Объявление, проверяем по тексту")
    public void filterNewsTest() {
        authorizationScreen.enterLogin(login, password);
//переходим в all news
        newsScreen.mainScreenNews();
// нажимаем на фильтр
        newsScreen.clickFilterNews();
// нажимаем на категорию
        newsScreen.clickCategory();
// выбираем категорию
        newsScreen.selectCategory("Объявление");
// сохраняем
        newsScreen.clickSaveFilter();
// проверяем по тексту
        newsScreen.checkFilterNewsTitle("Объявление");
}


    @Test
    @DisplayName("Удаление новостей ID 9")
    @Description("Авторизация, переходим во вкладку All news, нажимаем на карандаш, проверяем что кнопка удаления новости кликабельна")
    public void deleteNewsTest() {
        authorizationScreen.enterLogin(login, password);
//переходим в all news
        newsScreen.mainScreenNews();
//нажимаем добавить кнопка "карандаш"
        newsScreen.clickPencil();
//проверяем, что кнопка удаления кликабельна
        newsScreen.checkDeleteNewsButton(0);

}
}

