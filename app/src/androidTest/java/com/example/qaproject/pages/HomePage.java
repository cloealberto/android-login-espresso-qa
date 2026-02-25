package com.example.qaproject.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

import com.example.qaproject.R;

/**
 * Page Object da Home:
 * Ações e asserts da tela pós-login.
 */
public class HomePage {

    public HomePage assertWelcome(String email) {
        onView(withId(R.id.tvWelcome)).check(matches(withText("Welcome, " + email)));
        return this;
    }

    public void tapLogout() {
        onView(withId(R.id.btnLogout)).perform(click());
    }
}
