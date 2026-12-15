package pageobjects;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition;
import static androidx.test.espresso.matcher.ViewMatchers.Visibility.VISIBLE;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withEffectiveVisibility;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.containsString;

import static io.qameta.allure.kotlin.Allure.step;

import ru.edu.qamid.R;

public class QuotesScreen {

    private final int quotesButton = R.id.our_mission_image_button;
    private final int quotesTitle = R.id.our_mission_title_text_view;

    public void openQuotes() {
//        нажимаем на кнопку цитаты
        step("Нажимаем на кнопку Цитаты");
        onView(withId(quotesButton)).perform(click());
    }

//    проверяем заголовок Love is all
    public void checkTitle(String expectedTitle){
        step("Проверяем, что заголовок содержит текст: " + expectedTitle);
        onView(withId(quotesTitle)).check(matches(withText(expectedTitle)));

    }
//клик по первой цитате
    public void clickFirstQuote(){
        step("Нажимаем на первую цитату");
        onView(withId(R.id.our_mission_item_list_recycler_view)).
                perform(actionOnItemAtPosition(0, click()));
    }

//    проверка по тексту (не полностью)
    public void checkAuthorQuote(String author){
        step("Проверяем, что на экране виден текст, содержащий: " + author);
              onView(allOf(
                withText(containsString(author)),
                withEffectiveVisibility(VISIBLE)
        )).check(matches(isDisplayed()));
    }
}
