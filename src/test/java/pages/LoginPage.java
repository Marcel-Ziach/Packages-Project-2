package pages;

import config.PropertiesReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    private static final String usernameOrEmail = PropertiesReader.read("usernameOrEmail");
    private static final String password = PropertiesReader.read("password");

    /*****Web-element Repository*****/

    @FindBy(id = "user_login")
    private WebElement usernameOrEmailInput;

    @FindBy(id = "user_pass")
    private WebElement passwordInput;

    @FindBy(id = "wp-submit")
    private WebElement loginButton;

    /*****Operations on Web-elements*****/

    public void enterUsernameOrEmail() {
        usernameOrEmailInput.clear();
        usernameOrEmailInput.sendKeys(usernameOrEmail);
    }

    public void enterPassword() {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() { loginButton.click(); }

}
