package ru.edu.qamid.ui;

import static org.junit.Assert.fail;

import android.app.UiAutomation;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;

import androidx.test.platform.app.InstrumentationRegistry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ToastCatcher {
    private static final List<String> toastTexts = Collections.synchronizedList(new ArrayList<>());
    private static UiAutomation uiAutomation;

//          Включить перехват тостов — вызвать ДО действий, вызывающих тост

    public static void begin() {
        toastTexts.clear();
        uiAutomation = InstrumentationRegistry.getInstrumentation().getUiAutomation();
        uiAutomation.setOnAccessibilityEventListener(event -> {
            if (event.getEventType() == AccessibilityEvent.TYPE_NOTIFICATION_STATE_CHANGED) {
                String className = event.getClassName() == null
                        ? "" : event.getClassName().toString();
                if (className.contains("android.widget.Toast")) {
                    StringBuilder sb = new StringBuilder();
                    for (CharSequence cs : event.getText()) {
                        sb.append(cs).append(" ");
                    }
                    toastTexts.add(sb.toString().trim());
                }
            }
        });
    }

//         Дождаться тоста с текстом

    public static void assertToastShown(String expectedText, long timeoutMs) {
        long end = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < end) {
            for (String text : toastTexts) {
                if (text.contains(expectedText)) {
                    end(); // очистка слушателя
                    return; // тост найден — тест проходит
                }
            }
            SystemClock.sleep(100);
        }
        end();
        fail("Всплывающее сообщение с текстом '" + expectedText
                + "' не найдено в течение " + timeoutMs + " мс");
    }

//    Отключить перехват

    public static void end() {
        if (uiAutomation != null) {
            uiAutomation.setOnAccessibilityEventListener(null);
            uiAutomation = null;
        }
    }
}
