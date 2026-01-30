package ee.bigbank.tests;

import com.codeborne.selenide.Configuration;

import ee.bigbank.pages.LoanCalculatorPage;

import static com.codeborne.selenide.Selenide.closeWebDriver;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class LoanCalculatorTest {
    @BeforeAll
    static void setup() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://taotlus.bigbank.ee";
    }

    @Test
    void loanCalculatorPageOpens() {
        LoanCalculatorPage page = new LoanCalculatorPage();
        page.openPage();
        page.pageIsOpened();
        page.headingIsVisibleWithCorrectText("Vali sobiv summa ja periood");

    }

    @Test
    void loanCalculationTest() {
        LoanCalculatorPage page = new LoanCalculatorPage();
        page.openPage();
        page.loanCalculation("1000", "7", "€151.16");
    }

    @Test
    void calculationUpdatesOnAmountChangeTest() {
        LoanCalculatorPage page = new LoanCalculatorPage();
        page.openPage();
        page.calculationUpdatesOnAmountChange("6666");
    }

    @Test
    void calculationUpdatesOnPeriodChangeTest() {
        LoanCalculatorPage page = new LoanCalculatorPage();
        page.openPage();
        page.calculationUpdatesOnPeriodChange("7");
    }

    @Test
    void savedLoanAmountChoiceTest() {
        LoanCalculatorPage page = new LoanCalculatorPage();
        page.openPage();
        page.checkOfSavedLoanSelection("4770", "8");
    }

    @Test
    void incorrectPeriodInputTest() {
        LoanCalculatorPage page = new LoanCalculatorPage();
        page.openPage();
        page.incorrectPeriodInput("teeestt");

    }

    @Test
    void incorrectAmountInputTest() {
        LoanCalculatorPage page = new LoanCalculatorPage();
        page.openPage();
        page.incorrectAmountInput("teeestt");

    }

      @AfterAll
    static void tearDown() {
    closeWebDriver();
    }
    
}
