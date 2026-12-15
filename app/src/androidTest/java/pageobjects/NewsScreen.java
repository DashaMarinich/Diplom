package pageobjects;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isDialog;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isClickable;
import static androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static io.qameta.allure.kotlin.Allure.step;
import static ru.edu.qamid.ui.DeleteEspressoNewsTest.childAtPosition;

import androidx.test.espresso.assertion.ViewAssertions;

import ru.edu.qamid.R;

public class NewsScreen {
    private final int allNewsButton = R.id.all_news_text_view;
    private final int sortButton = R.id.news_sort_button;
    private final int filterButton = R.id.news_filter_button;
    private final int categoryNewsButton = R.id.filter_news_category_text_input_layout;
    private final int saveFilterButton = R.id.filter_news_apply_button;
    private final int pencilButton = R.id.news_edit_button;
    private final int addNewsButton = R.id.add_news_image_view;
    private final int newsCategoryButton = R.id.news_category_auto_complete;
    private final int dateNewsButton = R.id.news_publish_date_edit_text;
    private final int timeNewsButton = R.id.news_publish_time_edit_text;
    private final int descriptionNewsField = R.id.news_description_edit_text;
    private final int saveNewsButton = R.id.news_save_button;
    private final int newsItem = R.id.news_item_expand_image_view;
    private final int newsList = R.id.news_list_recycler_view;
    private final int itemDescriptionText = R.id.news_item_description_text_view;
    private final int editNewsButton = R.id.news_item_edit_image_view;
    private final int deleteNewsButton = R.id.news_item_delete_image_view;
    private final int mainMenuButton = R.id.main_menu_image_button;
    private final int newsTitle = R.id.news_item_title_text_view;


    public void mainScreenNews(){
        //нажимаем на all news
        step("Нажимаем на раздел All news");
        onView(withId(allNewsButton)).perform(click());
    }

//    проверка кнопки сортировка на кликабельность
    public void checkSortButtonClickable() {
        step("Проверяем кнопку сортировки на кликабельность");
        onView(withId(sortButton)).check(matches(isClickable()));
    }
    public void clickFilterNews() {
// нажимаем на фильтр
        step("Нажимаем на кнопку фильтр");
        onView(withId(filterButton)).perform(click());
    }

    public void clickCategory(){
        // нажимаем на категорию
        step("Нажимаем на категорию в фильтре");
        onView(withId(categoryNewsButton)).perform(click());
    }
    public void selectCategory(String category){
        // выбираем категорию
        step("Выбираем категорию: " + category);
        onView(withText(category))
                .inRoot(isPlatformPopup())
                .perform(click());
    }
    public void clickSaveFilter(){
        // сохраняем фильтр
        step("Нажимаем на кнопку сохранить в фильтре");
        onView((withId(saveFilterButton))).perform(click());
    }

    public void clickPencil(){
        //нажимаем добавить кнопка "карандаш"
        step("Нажимаем на карандаш");
        onView(withId(pencilButton)).perform(click());
    }

    public void clickAddNewsButton(){
        //нажимаем на кнопкку "плюс"
        step("Нажимаем на плюс");
        onView(withId(addNewsButton)).perform(click());
    }

    public void openNewsCategory(){
        //нажимаем на кнопку развернуть список категории
        step("Разворачиваем список категорий");
        onView(withId(newsCategoryButton)).perform(click());
    }

    public void clickDateNews(){
        //нажимаем на дату
        step("Нажимаем на дату");
        onView(withId(dateNewsButton)).perform(click());
    }

    public void clickOkButton(String buttonText){
        //ОК
        step("Нажимаем на кнопку: " + buttonText);
        onView(withText(buttonText))
                .inRoot(isDialog())
                .perform(click());
    }

    public void clickTimeNews(){
        //нажимаем на время
        step("Нажимаем на время");
        onView(withId(timeNewsButton)).perform(click());
    }

    public void addDescriptionNews(String description){
//        заполняем описание
        step("Заполняем описание новости: " + description);
        onView(withId(descriptionNewsField)).perform(replaceText(description));
    }

    public void clickSaveNews(){
        //нажмаем сохранить
        step("Нажимаем на кнопку сохранить новость");
        onView(withId(saveNewsButton)).perform(click());
    }

    public void expandNewsItem(int position) {
//        нажимаем развернуть
        step("Нажимаем развернуть новость на позиции: " + position);
        onView(allOf(
                withId(newsItem),
                isDescendantOfA(childAtPosition(withId(newsList), position))
        )).perform(click());
    }

    public void checkNewsTitle(int position, String descriptionText) {
        step("Проверяем, что новость на позиции " + position
                + " содержит описание: " + descriptionText);
        onView(allOf(
                withId(itemDescriptionText),
                withText(descriptionText),
                isDescendantOfA(childAtPosition(withId(newsList), position))
        )).check(matches(isDisplayed()));

    }


    public void clickSortButton() {
        step("Нажимаем на кнопку сортировка новостей");
        onView(withId(sortButton)).perform(click());
    }

    public void clickEditNewsButton(int position) {
        step("Нажимаем на редактировать новость на позиции: " + position);
        onView(allOf(
                withId(editNewsButton),
                isDescendantOfA(childAtPosition(withId(newsList), position))
        )).perform(click());
    }

    public void checkFilterNewsTitle(String expectedText) {
        // проверяем по тексту
        step("Проверяем, что виден элемент с текстом: " + expectedText);
        onView(withId(newsList))
                .check(matches(hasDescendant(allOf(
                        withId(newsTitle),
                        withText("Объявление")))));

    }

    public void checkDeleteNewsButton(int position){
        step("Проверяем, что кнопка удаления новости кликабельна");
        onView(allOf(
                withId(deleteNewsButton),
                isDescendantOfA(childAtPosition(withId(newsList), position))
        )).check(matches(isClickable()));
    }

    public void clickMenuButton(){
        step("Нажимаем на кнопку Меню");
        onView(withId(mainMenuButton)).perform(click());
    }

    public void clickPageTitle(String pageTitle){
//        переход между вкладками, нажимаем на вкладку с заголовком "News" или "Main"
        step("Переходим на вкладку с заголовком: " + pageTitle);
        onView(withText(pageTitle)).perform(click());

    }



}
