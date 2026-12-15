package pageobjects;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static io.qameta.allure.kotlin.Allure.step;

import ru.edu.qamid.R;

public class MainScreen {

    private final int authButton = R.id.authorization_image_button;
    private final int enterButton = R.id.enter_button;


    public void logOut() {
//               нажимаем на иконку авторизации
        step("Нажимаем на иконку авторизации" );
        onView((withId(authButton))).perform(click());
// нажимаем на выход
        step("Нажимаем на выход");
        onView(withText("Log out")).perform(click());
//проверяем по кнопке sign
        step("Проверяем, что вернулись на страницу авторизации по кнопке входа");
        onView(withId(enterButton)).check(matches(isDisplayed()));
    }

//    проверка что открыта страница News
    public void checkTitlePage(String itemText){
        step("Проверяем, что виден элемент с текстом: " + itemText);
        onView(withText(itemText)).check(matches(isDisplayed()));
    }


}
