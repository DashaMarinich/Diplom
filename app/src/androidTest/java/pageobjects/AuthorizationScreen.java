package pageobjects;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static io.qameta.allure.kotlin.Allure.step;
import static ru.edu.qamid.ui.TestUtils.waitFor;

import ru.edu.qamid.R;

public class AuthorizationScreen {

    private final int loginField = R.id.login_edit_text;
    private final int passwordField = R.id.password_edit_text;
    private final int enterButton = R.id.enter_button;
    private final int titleMain = R.id.all_news_text_view;

    public void enterLogin(String login, String password){
        step("Вводим логин: " + login);
        onView(withId(loginField)).perform(typeText(login),
                closeSoftKeyboard());
        step("Вводим пароль: " + password);
        onView(withId(passwordField)).perform(typeText(password),
                closeSoftKeyboard());
        step("Нажимаем на кнопку Sign in");
        onView(withId(enterButton)).perform(click());
        step("Ожидаем загрузку главного экрана 5 сек.");
        onView(isRoot()).perform(waitFor(5000));
    }

    public void enterInvalidLogin(String invalidLogin, String password){
        step("Вводим не валидный логин: " + invalidLogin);
        onView(withId(loginField)).perform(typeText(invalidLogin),
                closeSoftKeyboard());
        step("Вводим пароль: " + password);
        onView(withId(passwordField)).perform(typeText(password),
                closeSoftKeyboard());
        step("Нажимаем на кнопку Sign in" );
        onView(withId(enterButton)).perform(click());
    }

    public void enterInvalidPassword(String login, String invalidPassword){
        step("Вводим логин: " + login);
        onView(withId(loginField)).perform(typeText(login),
                closeSoftKeyboard());
        step("Вводим не валидный пароль: " + invalidPassword);
        onView(withId(passwordField)).perform(typeText(invalidPassword),
                closeSoftKeyboard());
        step("Нажимаем на кнопку Sign in" );
        onView(withId(enterButton)).perform(click());
    }

    public void checkTextAllNews(String expectedText){
        step("Проверяем, что заголовок содержит текст: " + expectedText);
        onView(withId(titleMain)).check(matches(withText(expectedText)));
    }

    public void clickEnter(){
        step("Нажимаем на кнопку Sign in" );
        onView(withId(enterButton)).perform(click());
    }

}
