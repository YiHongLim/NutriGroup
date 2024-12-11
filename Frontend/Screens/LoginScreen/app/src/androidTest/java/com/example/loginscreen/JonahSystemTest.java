//package com.example.loginscreen;
//
//
//import static androidx.test.core.app.ApplicationProvider.getApplicationContext;
//import static androidx.test.espresso.Espresso.onView;
//import static androidx.test.espresso.action.ViewActions.click;
//import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
//import static androidx.test.espresso.action.ViewActions.typeText;
//import static androidx.test.espresso.intent.Intents.init;
//import static androidx.test.espresso.intent.Intents.intended;
//import static androidx.test.espresso.intent.Intents.release;
//import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
//import static androidx.test.espresso.matcher.ViewMatchers.withId;
//import static androidx.test.espresso.matcher.ViewMatchers.withText;
//import static org.hamcrest.CoreMatchers.allOf;
//
//import android.content.ComponentName;
//
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.test.espresso.assertion.ViewAssertions;
//import androidx.test.espresso.intent.Intents;
//import androidx.test.ext.junit.rules.ActivityScenarioRule;
//import androidx.test.filters.LargeTest;
//import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;
//
//import org.junit.Rule;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//
////wrote my 4 tests in here.
//
//    @RunWith(AndroidJUnit4ClassRunner.class)
//    @LargeTest
//    public class JonahSystemTest {
//
//        private static final int DELAY_MS = 2000;
//
//        @Rule
//        public ActivityScenarioRule<RegisterScreen> ruleRegister = new ActivityScenarioRule<>(RegisterScreen.class);
//        @Rule
//        public ActivityScenarioRule<LoginScreen> ruleLogin = new ActivityScenarioRule<>(LoginScreen.class);
//
//        @Test
//        public void registerUserCheck() {
//            init();
//            String firstName = "Jonah";
//            String lastName = "Hamell";
//            String username = "jonahhamell";
//            String password = "password";
//            String email = "jonahhamell@example.com";
//
//            ruleRegister.getScenario().onActivity(activity -> {});
//
//            onView(withId(R.id.firstNameInput)).perform(click(), typeText(firstName), closeSoftKeyboard());
//            onView(withId(R.id.lastNameInput)).perform(click(), typeText(lastName), closeSoftKeyboard());
//            onView(withId(R.id.usernameInput)).perform(click(), typeText(username), closeSoftKeyboard());
//            onView(withId(R.id.passwordInput)).perform(click(), typeText(password), closeSoftKeyboard());
//            onView(withId(R.id.emailInput)).perform(click(), typeText(email), closeSoftKeyboard());
//
//            onView(withId(R.id.signupButton)).perform(click());
//
//            try { Thread.sleep(DELAY_MS); }
//            catch (InterruptedException e) {}
//
//            onView(withId(R.id.first_name)).check(ViewAssertions.matches(withText("null")));
//
//            release();
//        }
//
//        //created another test to ensure login is working
//
//        public void loginCheck() {
//            Intents.init();
//            String username = "JohnDoe";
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
//            try {  Thread.sleep(DELAY_MS);  }
//            catch (InterruptedException e) {  }
//
//            intended(allOf(hasComponent(Dashboard.class.getName())));
//
//            try {  Thread.sleep(DELAY_MS);  }
//            catch (InterruptedException e) {  }
//
//            // check if username is set, and if the dashboard username is updated
//            onView(withId(R.id.first_name)).check(ViewAssertions.matches(withText(username)));
//
//            Intents.release();
//
//        }
//
//    }
//
//}
