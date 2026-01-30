package ee.bigbank.pages;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.time.Duration;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;

public class LoanCalculatorPage {

    private SelenideElement amountHandle() {
        return $("#header-calculator-amount input");

    }

    private SelenideElement periodHandle() {
        return $("#header-calculator-period input");

    }

    private SelenideElement monthlyPayment() {
        return $x("//div[contains(@class,'bb-labeled-value')]" +
                "[.//div[contains(@class,'bb-labeled-value__label') and normalize-space()='Kuumakse']]" +
                "//div[@data-testid='bb-labeled-value__value']");
    }

    private SelenideElement amountText() {
        return $("[data-testid='bb-edit-amount__amount']");
    }

    private SelenideElement continueButton() {
        return $(".bb-calculator-modal__submit-button").shouldBe(visible, enabled);
    }

    /** Opens calculator page with query parameters (default amount/period). */
    public void openPage() {
        open("/?amount=5000&period=60&productName=SMALL_LOAN&loanPurpose=DAILY_SETTLEMENTS");
    }

    /** Basic “page loaded” check. */
    public void pageIsOpened() {
        $("body").shouldBe(visible);
    }

    /** Verifies modal heading text (smoke check for correct UI). */
    public void headingIsVisibleWithCorrectText(String text) {
        $("span.bb-calculator-modal__heading")
                .shouldBe(visible)
                .shouldHave(text(text));
    }

    /**
     * Performs the calculation and compares the expected result with the obtained
     * result.
     */
    public void loanCalculation(String amountValue, String periodValue, String expectedMonthlyPayment) {
        calculation(amountValue, periodValue);
        SelenideElement monthlyPayment = monthlyPayment();
        monthlyPayment.shouldNotHave(exactText(""), Duration.ofSeconds(5));
        monthlyPayment.shouldHave(exactText(expectedMonthlyPayment), Duration.ofSeconds(5));
        assertEquals( expectedMonthlyPayment,monthlyPayment.getText());
    }

    /**
     * Negative check: period input should reject invalid input.
     * We set value and assert that final field value is NOT equal to inserted
     * incorrect value
     */
    public void incorrectPeriodInput(String periodValue) {
        SelenideElement period = periodHandle();
        setInputValue(period, periodValue);
        assertNotEquals(period.getValue(), periodValue);

    }

    /**
     * Negative check: amount input should reject invalid input.
     * We set value and assert that final field value is NOT equal to inserted
     * incorrect value
     */
    public void incorrectAmountInput(String amount) {
        SelenideElement amountValue = amountHandle();
        setInputValue(amountValue, amount);
        assertNotEquals(amountValue.getValue(), amount);

    }

    /**
     * Verifies that monthly payment is recalculated when amount changes.
     */
    public void calculationUpdatesOnAmountChange(String amountValue) {
        SelenideElement amount = amountHandle().shouldBe(visible, enabled);
        SelenideElement payment = monthlyPayment().shouldBe(visible);

        payment.shouldNotHave(exactText(""), Duration.ofSeconds(1));
        String oldPayment = payment.getText().trim();
        setInputValue(amount, amountValue);
        payment.shouldNotHave(text(oldPayment), Duration.ofSeconds(1));
    }

    /**
     * Verifies that monthly payment is recalculated when period changes.
     */
    public void calculationUpdatesOnPeriodChange(String periodValue) {
        SelenideElement period = periodHandle().shouldBe(visible, enabled);
        SelenideElement payment = monthlyPayment().shouldBe(visible);
        payment.shouldNotHave(exactText(""), Duration.ofSeconds(1));
        String oldMonthlyPayment = payment.getText().trim();
        setInputValue(period, periodValue);
        payment.shouldNotHave(text(oldMonthlyPayment), Duration.ofSeconds(1));
 

    }

    public void setInputValue(SelenideElement el, String value) {
        executeJavaScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
                        "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                el, value);
    }

    /**
     * Verifies that chosen amount/period are preserved after pressing Continue.
     */
    public void checkOfSavedLoanSelection(String amountValue, String periodValue) {
        calculation(amountValue, periodValue);
        SelenideElement continueButton = continueButton().shouldBe(visible, enabled);
        SelenideElement amountselection = amountText().shouldBe(visible, enabled);
        SelenideElement amount = amountHandle().shouldBe(visible, enabled);
        String loanamount = amount.getValue().toString().replace(",", "");
        continueButton.click();
        // sleep(300);
        String selectedamount = amountselection.getText().replace(" €", "").trim();
        assertEquals(loanamount, selectedamount);

    }

    /**
     * Sets amount and period and waits until monthly payment is calculated (not
     * empty).
     */
    public void calculation(String amountValue, String periodValue) {
        SelenideElement amount = amountHandle().shouldBe(visible, enabled);
        SelenideElement period = periodHandle();
        setInputValue(amount, amountValue);
        setInputValue(period, periodValue);

    }
}