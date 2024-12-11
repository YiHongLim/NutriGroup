package com.example.loginscreen;

import static androidx.test.core.app.ApplicationProvider.getApplicationContext;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.init;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.Intents.release;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.Matchers.greaterThan;

import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class JonahSystemTest {

    private static final int DELAY_MS = 2000;

    @Rule
    public ActivityScenarioRule<RegisterScreen> ruleRegister = new ActivityScenarioRule<>(RegisterScreen.class);

    @Rule
    public ActivityScenarioRule<LoginScreen> ruleLogin = new ActivityScenarioRule<>(LoginScreen.class);

    @Test
    public void checkIfListHasItems() {
        Intents.init();
        try {
            String username = "johndoe";
            String password = "password123";

            //Run login activity
           ruleLogin.getScenario().onActivity(activity -> {
           });

            // Enter username and password
            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());

            // Click the login button
            onView(withId(R.id.loginButton)).perform(click());

            // Wait for background tasks (like network requests)
            Thread.sleep(DELAY_MS);

            // Verify that the Dashboard activity has opened
            intended(allOf(hasComponent(Dashboard.class.getName())));

            Thread.sleep(DELAY_MS);  // Delay to ensure transition completes

            // Click on the profile button to navigate to the UserInfo activity
            onView(withId(R.id.group)).perform(click());

            // Wait for the UserInfo activity to open
            Thread.sleep(DELAY_MS);

            // Verify that the UserInfo activity is launched
            intended(allOf(hasComponent(GroupDashboard.class.getName())));

            onView(withId(R.id.currentGroupsListView)).check(matches(isDisplayed()));

            // Use ListViewItemCountAssertion as a ViewAssertion
            onView(withId(R.id.currentGroupsListView)).check(new ListViewItemCountAssertion(greaterThan(0)));

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            Intents.release();
        }
    }

    @Test
    public void registerUserCheck() {
        // Initialize Intents to start capturing them
        Intents.init();
        try {
            // Data for the registration form
            String firstName = "Doy";
            String lastName = "Doy";
            String username = "DoyDoy";
            String password = "thisdoesntwork";
            String email = "icantdothisanymore@yes.com";

            ruleLogin.getScenario().onActivity(activity -> {
            });

            onView(withId(R.id.registerButton)).perform(click());

            intended(hasComponent(RegisterScreen.class.getName()));

            // Perform actions to fill in the registration form
            onView(withId(R.id.firstNameInput)).perform(typeText(firstName), closeSoftKeyboard());
            onView(withId(R.id.lastNameInput)).perform(typeText(lastName), closeSoftKeyboard());
            onView(withId(R.id.usernameInput)).perform(typeText(username), closeSoftKeyboard());
            onView(withId(R.id.passwordInput)).perform(typeText(password), closeSoftKeyboard());
            onView(withId(R.id.emailInput)).perform(typeText(email), closeSoftKeyboard());

            // Click on the sign-up button
            onView(withId(R.id.signupButton)).perform(click());


            try {
                Thread.sleep(DELAY_MS);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Verify that the Dashboard activity was launched
            intended(hasComponent(Dashboard.class.getName()));

            // Verify that the first name text is correctly displayed in the Dashboard
            onView(withId(R.id.first_name)).check(matches(withText("Hello, DoyDoy")));

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            Intents.release();
        }
    }

        @Test
    public void postWater() {
        Intents.init();
        try {
            String username = "johndoe";
            String password = "password123";
            String goal = "200";

            ruleLogin.getScenario().onActivity(activity -> {});

            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());

            onView(withId(R.id.loginButton)).perform(click());

            Thread.sleep(DELAY_MS);

            intended(allOf(hasComponent(Dashboard.class.getName())));

            Thread.sleep(DELAY_MS);

            onView(withId(R.id.water)).perform(click());

            Thread.sleep(DELAY_MS);

            intended(allOf(hasComponent(waterDashboard.class.getName())));

            onView(withId(R.id.btnAddWater)).perform(click());

            intended(allOf(hasComponent(addWater.class.getName())));

            onView(withId(R.id.etWaterAmount)).perform(click(), typeText(goal), closeSoftKeyboard());

            onView(withId(R.id.btnConfirmAddWater)).perform(click());

            Thread.sleep(DELAY_MS);

            onView(withId(R.id.tvTitle)).check(matches(withText("Water Progress Tracker")));

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            Intents.release();
        }
    }

    public void AddGroup() {
        Intents.init(); // Ensure this is called before any interaction with intents
        try {
            String username = "johndoe";
            String password = "password123";



            // runs activity
            ruleLogin.getScenario().onActivity(activity -> {});

            // enter username and password
            onView(withId(R.id.username)).perform(click(), typeText(username), closeSoftKeyboard());
            onView(withId(R.id.password)).perform(click(), typeText(password), closeSoftKeyboard());

            // click login button
            onView(withId(R.id.loginButton)).perform(click());

            Thread.sleep(DELAY_MS);

            // Ensure only one intent is fired for the Dashboard
            intended(allOf(hasComponent(Dashboard.class.getName())));

            Thread.sleep(DELAY_MS);

            onView(withId(R.id.group)).perform(click());
            intended(allOf(hasComponent(GroupDashboard.class.getName())));

            onView(withId(R.id.))



            Thread.sleep(DELAY_MS);

            intended(allOf(hasComponent(UpdatePersonalGoal.class.getName())));

            onView(withId(R.id.caloriesInput)).perform(click(), typeText(cals), closeSoftKeyboard());
            onView(withId(R.id.fatInput)).perform(click(), typeText(fat), closeSoftKeyboard());
            onView(withId(R.id.proteinInput)).perform(click(), typeText(protein), closeSoftKeyboard());
            onView(withId(R.id.carbsInput)).perform(click(), typeText(carbs), closeSoftKeyboard());

            Thread.sleep(DELAY_MS);

            onView(withId(R.id.updateButton)).perform(click());

            // Delay to ensure that the intent has completed before we perform further checks
            Thread.sleep(DELAY_MS);

            // Refresh button click to update the dashboard with new goals and food data
            onView(withId(R.id.refresh)).perform(click());

            Thread.sleep(DELAY_MS);

            // Assertions for goal values
            onView(withId(R.id.cal_goal_num)).check(matches(withText(cals)));
            onView(withId(R.id.protein_goal_num)).check(matches(withText(protein)));
            onView(withId(R.id.carb_goal_num)).check(matches(withText(carbs)));
            onView(withId(R.id.fat_goal_num)).check(matches(withText(fat)));

        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            // Release any intents after all tests and assertions are completed
            Intents.release();
        }
    }


}



