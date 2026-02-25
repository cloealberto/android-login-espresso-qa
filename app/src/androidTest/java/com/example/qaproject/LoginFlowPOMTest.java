package com.example.qaproject;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.qaproject.pages.HomePage;
import com.example.qaproject.pages.LoginPage;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Testes UI com Page Object Model:
 * - Mais legível
 * - Mais fácil de manter
 */
@RunWith(AndroidJUnit4.class)
public class LoginFlowPOMTest {

    @Rule
    public ActivityScenarioRule<LoginActivity> rule =
            new ActivityScenarioRule<>(LoginActivity.class);

    private LoginPage login;
    private HomePage home;

    @Before
    public void setup() {
        // Limpa prefs antes de cada teste (evita flakiness)
        Context ctx = ApplicationProvider.getApplicationContext();
        SharedPreferences prefs = ctx.getSharedPreferences(LoginActivity.PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().clear().apply();

        login = new LoginPage();
        home = new HomePage();
    }

    @Test
    public void emptyFields_showRequiredError() {
        login.tapLogin();
        login.assertError("Email and password are required");
    }

    @Test
    public void invalidEmail_showsInvalidEmailError() {
        login.typeEmail("not-an-email")
                .typePassword("1234")
                .tapLogin();

        login.assertError("Invalid email");
    }

    @Test
    public void validLogin_navigatesToHome() {
        String email = "qa@test.com";

        login.typeEmail(email)
                .typePassword("1234")
                .tapLogin();

        home.assertWelcome(email);
    }

    @Test
    public void rememberMe_prefillsEmailOnNextOpen() {
        String email = "save@me.com";

        login.typeEmail(email)
                .typePassword("1234")
                .toggleRememberMe()
                .tapLogin();

        // Fecha a activity atual e reabre (simula "abrir de novo")
        rule.getScenario().close();

        // Reabre uma nova instância do LoginActivity
        new ActivityScenarioRule<>(LoginActivity.class).getScenario();

        // Agora deve estar prefill
        new LoginPage().assertEmailPrefilled(email);
    }

    @Test
    public void logout_returnsToLoginAndClearsEmail() {
        String email = "logout@test.com";

        login.typeEmail(email)
                .typePassword("1234")
                .toggleRememberMe()
                .tapLogin();

        home.tapLogout();

        // Estamos de volta na tela de login (botão visível)
        // E o email deve estar vazio (logout limpou)
        // (assert simples direto pelo page object)
        new LoginPage().assertEmailPrefilled("") ; // se isso falhar, ajustamos abaixo
    }
}