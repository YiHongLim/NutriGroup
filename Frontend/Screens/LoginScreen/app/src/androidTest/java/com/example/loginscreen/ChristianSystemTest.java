//package com.example.loginscreen;
//
//import static androidx.test.espresso.Espresso.onData;
//import static androidx.test.espresso.Espresso.onView;
//import static androidx.test.espresso.action.ViewActions.clearText;
//import static androidx.test.espresso.action.ViewActions.click;
//import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
//import static androidx.test.espresso.action.ViewActions.replaceText;
//import static androidx.test.espresso.action.ViewActions.typeText;
//import static androidx.test.espresso.assertion.ViewAssertions.matches;
//import static androidx.test.espresso.intent.Intents.intended;
//import static androidx.test.espresso.intent.Intents.init;
//import static androidx.test.espresso.intent.Intents.release;
//import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
//import static androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra;
//import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
//import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
//import static androidx.test.espresso.matcher.ViewMatchers.withId;
//import static androidx.test.espresso.matcher.ViewMatchers.withText;
//
//import android.content.Context;
//
//import androidx.test.core.app.ActivityScenario;
//import androidx.test.espresso.Espresso;
//import androidx.test.espresso.UiController;
//import androidx.test.espresso.ViewAction;
//import androidx.test.espresso.ViewAssertion;
//import androidx.test.espresso.assertion.ViewAssertions;
//import androidx.test.espresso.base.InterruptableUiController;
//import androidx.test.espresso.contrib.RecyclerViewActions;
//import androidx.test.espresso.intent.Intents;
//import androidx.test.ext.junit.rules.ActivityScenarioRule;
//import androidx.test.filters.LargeTest;
//import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;
//import androidx.test.platform.app.InstrumentationRegistry;
//import androidx.test.ext.junit.runners.AndroidJUnit4;
//import androidx.recyclerview.widget.RecyclerView;
//
//
//import org.hamcrest.Matcher;
//import org.junit.Rule;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//
//import static org.hamcrest.CoreMatchers.allOf;
//import static org.hamcrest.Matchers.anything;
//import static org.hamcrest.Matchers.greaterThan;
//import static org.junit.Assert.*;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.Button;
//
//@RunWith(AndroidJUnit4ClassRunner.class)
//@LargeTest
//public class ChristianSystemTest {
//
//    private static final int DELAY_MS = 2000;
//
//    @Rule
//    public ActivityScenarioRule<LoginScreen> ruleLogin = new ActivityScenarioRule<>(LoginScreen.class);
//
//
//    @Test
//    public void loginCheck() {
//        Intents.init();
//        try {
//            String username = "johndoe";
//            String password = "password123";
//            // runs activity
//            ruleLogin.getScenario().onActivity(activity -> {});
//
//            // enter username and password
//            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
//            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());
//
//            // click login button
//            onView(withId(R.id.loginButton)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            intended(allOf(hasComponent(Dashboard.class.getName())));
//
//            Thread.sleep(DELAY_MS);
//
//            // check if username is set, and if the dashboard username is updated
//            onView(withId(R.id.first_name)).check(matches(withText("Hello, johndoe")));
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        } finally {
//            Intents.release();
//        }
//    }
//
//    @Test
//    public void userInfoCheck() {
//        Intents.init();
//        try {
//            String username = "johndoe";
//            String password = "password123";
//            String email = "johndoe@example.com";
//
//            // Run login activity
//            ruleLogin.getScenario().onActivity(activity -> {});
//
//            // Enter username and password
//            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
//            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());
//
//            // Click the login button
//            onView(withId(R.id.loginButton)).perform(click());
//
//            // Wait for background tasks (like network requests)
//            Thread.sleep(DELAY_MS);
//
//            // Verify that the Dashboard activity has opened
//            intended(allOf(hasComponent(Dashboard.class.getName())));
//
//            Thread.sleep(DELAY_MS);  // Delay to ensure transition completes
//
//            // Click on the profile button to navigate to the UserInfo activity
//            onView(withId(R.id.profile)).perform(click());
//
//            // Wait for the UserInfo activity to open
//            Thread.sleep(DELAY_MS);
//
//            // Verify that the UserInfo activity is launched
//            intended(allOf(hasComponent(UserInfo.class.getName())));
//
//            // Check if the user information is correctly displayed
//            onView(withId(R.id.username_text)).check(matches(withText(username)));
//            onView(withId(R.id.email_text)).check(matches(withText(email)));
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        } finally {
//            Intents.release();  // Ensure release is called after every test
//        }
//    }
//
//    @Test
//    public void checkIfListHasItems() {
//        Intents.init();
//        try {
//            String username = "johndoe";
//            String password = "password123";
//
//            // Run login activity
//            ruleLogin.getScenario().onActivity(activity -> {});
//
//            // Enter username and password
//            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
//            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());
//
//            // Click the login button
//            onView(withId(R.id.loginButton)).perform(click());
//
//            // Wait for background tasks (like network requests)
//            Thread.sleep(DELAY_MS);
//
//            // Verify that the Dashboard activity has opened
//            intended(allOf(hasComponent(Dashboard.class.getName())));
//
//            Thread.sleep(DELAY_MS);  // Delay to ensure transition completes
//
//            // Click on the profile button to navigate to the UserInfo activity
//            onView(withId(R.id.social)).perform(click());
//
//            // Wait for the UserInfo activity to open
//            Thread.sleep(DELAY_MS);
//
//            // Verify that the UserInfo activity is launched
//            intended(allOf(hasComponent(SocialMedia.class.getName())));
//
//            onView(withId(R.id.list)).check(matches(isDisplayed()));
//
//            // Use ListViewItemCountAssertion as a ViewAssertion
//            onView(withId(R.id.list)).check(new ListViewItemCountAssertion(greaterThan(0)));
//
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } finally {
//            Intents.release();
//        }
//    }
//
//
//    @Test
//    public void goalPutCheck() {
//        Intents.init(); // Ensure this is called before any interaction with intents
//        try {
//            String username = "johndoe";
//            String password = "password123";
//            String cals = "2000";
//            String protein = "180";
//            String carbs = "100";
//            String fat = "80";
//
//            // runs activity
//            ruleLogin.getScenario().onActivity(activity -> {});
//
//            // enter username and password
//            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
//            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());
//
//            // click login button
//            onView(withId(R.id.loginButton)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            // Ensure only one intent is fired for the Dashboard
//            intended(allOf(hasComponent(Dashboard.class.getName())));
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.setGoal)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            intended(allOf(hasComponent(UpdatePersonalGoal.class.getName())));
//
//            onView(withId(R.id.caloriesInput)).perform(click(), typeText(cals), closeSoftKeyboard());
//            onView(withId(R.id.fatInput)).perform(click(), typeText(fat), closeSoftKeyboard());
//            onView(withId(R.id.proteinInput)).perform(click(), typeText(protein), closeSoftKeyboard());
//            onView(withId(R.id.carbsInput)).perform(click(), typeText(carbs), closeSoftKeyboard());
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.updateButton)).perform(click());
//
//            // Delay to ensure that the intent has completed before we perform further checks
//            Thread.sleep(DELAY_MS);
//
//            // Refresh button click to update the dashboard with new goals and food data
//            onView(withId(R.id.refresh)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            // Assertions for goal values
//            onView(withId(R.id.cal_goal_num)).check(matches(withText(cals)));
//            onView(withId(R.id.protein_goal_num)).check(matches(withText(protein)));
//            onView(withId(R.id.carb_goal_num)).check(matches(withText(carbs)));
//            onView(withId(R.id.fat_goal_num)).check(matches(withText(fat)));
//
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        } finally {
//            // Release any intents after all tests and assertions are completed
//            Intents.release();
//        }
//    }
//
//
//    @Test
//    public void postWeight() {
//        Intents.init();
//        try {
//            String username = "johndoe";
//            String password = "password123";
//            String weightName = "Bench Press";
//            String reps = "10";
//            String sets = "3";
//            String weight = "100";
//
//            ruleLogin.getScenario().onActivity(activity -> {});
//
//            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
//            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());
//
//            onView(withId(R.id.loginButton)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            intended(allOf(hasComponent(Dashboard.class.getName())));
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.workout_button)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            intended(allOf(hasComponent(WorkoutTracker.class.getName())));
//
//            onView(withId(R.id.add_weightlifting_button)).perform(click());
//
//            intended(allOf(hasComponent(AddWeightLifting.class.getName())));
//
//            onView(withId(R.id.name_input)).perform(click(), typeText(weightName), closeSoftKeyboard());
//            onView(withId(R.id.sets_input)).perform(click(), typeText(sets), closeSoftKeyboard());
//            onView(withId(R.id.reps_input)).perform(click(), typeText(reps), closeSoftKeyboard());
//            onView(withId(R.id.weight_input)).perform(click(), typeText(weight), closeSoftKeyboard());
//
//            onView(withId(R.id.add_set_button)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.refresh_button));
//
//            onView(withId(R.id.weightlifting_list)).check(matches(isDisplayed()));
//
//            onView(withId(R.id.weightlifting_list)).check(new ListViewItemCountAssertion(greaterThan(0)));
//
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } finally {
//            Intents.release();
//        }
//    }
//
//
//
//    @Test
//    public void postCardio() {
//        Intents.init();
//        try {
//            String username = "johndoe";
//            String password = "password123";
//            String cardioName = "Running";
//            String duration = "30";
//            String intensity = "10";
//            String goalCals = "300";
//
//            ruleLogin.getScenario().onActivity(activity -> {});
//
//            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
//            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());
//
//            onView(withId(R.id.loginButton)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            intended(allOf(hasComponent(Dashboard.class.getName())));
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.workout_button)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            intended(allOf(hasComponent(WorkoutTracker.class.getName())));
//
//            onView(withId(R.id.add_cardio_button)).perform(click());
//
//            intended(allOf(hasComponent(AddCardio.class.getName())));
//
//            onView(withId(R.id.name_input)).perform(click(), typeText(cardioName), closeSoftKeyboard());
//            onView(withId(R.id.duration_input)).perform(click(), typeText(duration), closeSoftKeyboard());
//            onView(withId(R.id.intensity_input)).perform(click(), typeText(intensity), closeSoftKeyboard());
//
//            onView(withId(R.id.add_cardio_button)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.refresh_button));
//
//            onView(withId(R.id.cardio_list)).check(matches(isDisplayed()));
//
//            onView(withId(R.id.cardio_list)).check(new ListViewItemCountAssertion(greaterThan(0)));
//
//            onView(withId(R.id.total_calories_value)).check(matches(withText(goalCals)));
//
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } finally {
//            Intents.release();
//        }
//    }
//
//    @Test
//    public void checkNotifications() {
//        Intents.init();
//        try {
//            String username = "johndoe";
//            String password = "password123";
//
//
//            ruleLogin.getScenario().onActivity(activity -> {});
//
//            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
//            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());
//
//            onView(withId(R.id.loginButton)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            intended(allOf(hasComponent(Dashboard.class.getName())));
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.social)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            intended(allOf(hasComponent(SocialMedia.class.getName())));
//
//            onView(withId(R.id.notification_button)).perform(click());
//
//            intended(allOf(hasComponent(NotificationCenter.class.getName())));
//
//            Thread.sleep(DELAY_MS);
//
//
//            onView(withId(R.id.notification_list)).check(matches(isDisplayed()));
//
//            onView(withId(R.id.notification_list)).check(new ListViewItemCountAssertion(greaterThan(0)));
//
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } finally {
//            Intents.release();
//        }
//    }
//    @Test
//    public void userPost() {
//        Intents.init();
//        try {
//            String username = "janedoe";
//            String password = "password123";
//
//            String url = "https://th.bing.com/th/id/OIP.wtLgZchJQ2MJP0jRGsiVdgHaHa?w=178&h=180&c=7&r=0&o=5&pid=1.7";
//            String caption = "This is my caption hahaha";
//
//            ruleLogin.getScenario().onActivity(activity -> {});
//
//            // Enter username and password
//            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
//            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());
//
//            // Click the login button
//            onView(withId(R.id.loginButton)).perform(click());
//
//            // Wait for background tasks (like network requests)
//            Thread.sleep(DELAY_MS);
//
//            // Verify that the Dashboard activity has opened
//            intended(allOf(hasComponent(Dashboard.class.getName())));
//
//            Thread.sleep(DELAY_MS);  // Delay to ensure transition completes
//
//            // Click on the profile button to navigate to the UserInfo activity
//            onView(withId(R.id.profile)).perform(click());
//
//            // Wait for the UserInfo activity to open
//            Thread.sleep(DELAY_MS);
//
//            // Verify that the UserInfo activity is launched
//            intended(allOf(hasComponent(UserInfo.class.getName())));
//
//            onView(withId(R.id.add_post)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            intended(allOf(hasComponent(AddPost.class.getName())));
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.add_post)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.editImageUrl)).perform(click(), typeText(url), closeSoftKeyboard());
//            onView(withId(R.id.editTextCaption)).perform(click(), typeText(caption), closeSoftKeyboard());
//
//            onView(withId(R.id.buttonPost)).perform(click());
//
//            Thread.sleep(DELAY_MS);
//
//            onView(withId(R.id.post_list)).check(matches(isDisplayed()));
//
//            // Use ListViewItemCountAssertion as a ViewAssertion
//            onView(withId(R.id.post_list)).check(new ListViewItemCountAssertion(greaterThan(0)));
//
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } finally {
//
//        }
//    }
//
//
//
//
//
//}
