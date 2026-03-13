package com.example.androiduitesting;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.Espresso.pressBack;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.anything;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.allOf;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Instrumented UI tests for ShowActivity using Espresso.
 *
 * Test 1 – testActivitySwitch:   Verifies that clicking a city in the list
 *                                 navigates to ShowActivity.
 * Test 2 – testCityNameConsistent: Verifies the city name displayed in
 *                                  ShowActivity matches the one that was clicked.
 * Test 3 – testBackButton:        Verifies that pressing the BACK button in
 *                                  ShowActivity returns the user to MainActivity.
 */
@RunWith(AndroidJUnit4.class)
@LargeTest
public class ShowActivityTest {

    private static final String TEST_CITY = "Tokyo";

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    /**
     * Add a city to the list before each test so there is always an item to click.
     */
    @Before
    public void addCityToList() {
        // Open the name-entry field
        onView(withId(R.id.button_add)).perform(click());
        // Type the city name and confirm
        onView(withId(R.id.editText_name))
                .perform(typeText(TEST_CITY), closeSoftKeyboard());
        onView(withId(R.id.button_confirm)).perform(click());
    }

    /**
     * Test 1 – Activity switch
     * Clicks the first city in the list and checks that ShowActivity is
     * brought to the foreground (the city-name TextView becomes visible).
     */
    @Test
    public void testActivitySwitch() {
        // Click the first item in the city list
        onData(anything())
                .inAdapterView(withId(R.id.city_list))
                .atPosition(0)
                .perform(click());

        // ShowActivity's city-name TextView should now be visible on screen
        onView(withId(R.id.textView_cityName)).check(matches(isDisplayed()));
    }

    /**
     * Test 2 – City name consistency
     * Clicks the city named TEST_CITY and verifies that ShowActivity displays
     * exactly that same name.
     */
    @Test
    public void testCityNameConsistent() {
        // Click the first item (which is TEST_CITY we added in @Before)
        onData(allOf(is(instanceOf(String.class)), is(TEST_CITY)))
                .inAdapterView(withId(R.id.city_list))
                .perform(click());

        // The city name shown in ShowActivity must match what was clicked
        onView(withId(R.id.textView_cityName))
                .check(matches(withText(TEST_CITY)));
    }

    /**
     * Test 3 – Back button
     * Navigates into ShowActivity, taps the BACK button, and confirms that
     * MainActivity is displayed again (the city list is visible).
     */
    @Test
    public void testBackButton() {
        // Navigate to ShowActivity
        onData(anything())
                .inAdapterView(withId(R.id.city_list))
                .atPosition(0)
                .perform(click());

        // Tap the explicit BACK button inside ShowActivity
        onView(withId(R.id.button_back)).perform(click());

        // MainActivity's city list should be visible again
        onView(withId(R.id.city_list)).check(matches(isDisplayed()));
    }
}
