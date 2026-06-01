package pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class registrationPage {
    private final String TITLE_TEXT = "Student Registration Form";

    private SelenideElement
            lastNameInput = $("#lastName"),
            firstNameInput = $("#firstName");

    public void openPage() {

        open("/automation-practice-form");
        $(".practice-form-wrapper").shouldHave(text(TITLE_TEXT));
        executeJavaScript("$('#fixedban').remove()");
        executeJavaScript("$('footer').remove()");
    }

    public void setFirstName(String value) {
        firstNameInput.setValue(value);

    }

    public void setLastName(String value) {
        lastNameInput.setValue(value);
    }

    public void clearFirstName() {
        lastNameInput.clear();
    }

    public void setEmail(String value) {
        $("#email").setValue(value);
    }
}
