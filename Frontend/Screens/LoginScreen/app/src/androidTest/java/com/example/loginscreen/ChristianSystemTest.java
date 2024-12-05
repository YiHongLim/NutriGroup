package com.example.loginscreen;



import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.clearText;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.Intents.init;
import static androidx.test.espresso.intent.Intents.release;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.content.Context;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.ViewAssertion;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.hamcrest.CoreMatchers.allOf;
import static org.junit.Assert.*;
import android.view.View;

@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class ChristianSystemTest {

    private static final int DELAY_MS = 2000;

    @Rule
    public ActivityScenarioRule<LoginScreen> ruleLogin = new ActivityScenarioRule<>(LoginScreen.class);

    @Test
    public void loginCheck() {
        Intents.init();
        String username = "JohnDoe";
        String password = "password123";
        // runs activity
        ruleLogin.getScenario().onActivity(activity -> {});

        // enter username and password
        onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
        onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());

        // click login button
        onView(withId(R.id.loginButton)).perform(click());

        try {  Thread.sleep(DELAY_MS);  }
        catch (InterruptedException e) {  }

        intended(allOf(  hasComponent(Dashboard.class.getName())  ));

        try {  Thread.sleep(DELAY_MS);  }
        catch (InterruptedException e) {  }

        // check if username is set, and if the dashboard username is updated
        onView(withId(R.id.first_name)).check(ViewAssertions.matches(withText(username)));

        Intents.release();

    }
}