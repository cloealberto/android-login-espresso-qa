package com.example.qaproject.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.*;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.*;

import com.example.qaproject.R;

/**
 * Page Object da tela de Login:
 * Centraliza seletores e ações.
 * Se mudar um ID, você muda aqui e não quebra todos os testes.
 */
public class LoginPage {

    public LoginPage typeEmail(String email) {
        onView(withId(R.id.etEmail)).perform(replaceText(email), closeSoftKeyboard());
        return this;
    }

    public LoginPage typePassword(String pass) {
        onView(withId(R.id.etPassword)).perform(replaceText(pass), closeSoftKeyboard());
        return this;
    }

    public LoginPage toggleRememberMe() {
        onView(withId(R.id.cbRememberMe))
                .perform(scrollTo(), click())
                .check(matches(isChecked()));
        return this;
    }

    public void tapLogin() {
        onView(withId(R.id.btnLogin)).perform(click());
    }

    public LoginPage assertError(String msg) {
        onView(withId(R.id.tvError)).check(matches(withText(msg)));
        return this;
    }

    public LoginPage assertEmailPrefilled(String email) {
        onView(withId(R.id.etEmail)).check(matches(withText(email)));
        onView(withId(R.id.cbRememberMe)).check(matches(isChecked()));
        return this;
    }
}
