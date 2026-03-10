package pages;

import config.PropertiesReader;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class PackagesPage {

    private WebDriver driver;

    public PackagesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /*****Variables*****/

    private static final String packagePrice = PropertiesReader.read("packagePrice");
    private static final String productNameOne = PropertiesReader.read("productNameOne");
    private static final String productNameTwo = PropertiesReader.read("productNameTwo");
    private static final String shortDescription = PropertiesReader.read("shortDescription");

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[contains(@class,'toplevel_page_publigo-packages')]")
    private WebElement packagesMainButton;

    @FindBy(xpath = "//button[text()='Dodaj pakiet']")
    private WebElement addPackageButton;

    @FindBy(xpath = "//input[@id='name' and contains(@class,'single-field')]")
    private WebElement packageNameInput;

    @FindBy(xpath = "//input[@id='price' and contains(@class,'single-field')]")
    private WebElement packagePriceInput;

    @FindBy(id = "save-bundles_popup_editor")
    private WebElement saveAndEditButton;

    @FindBy(id = "contents")
    private WebElement packageContentsButton;

    @FindBy(xpath = "//button[contains(.,'Dodaj produkt')]")
    private WebElement addProductButton;

    @FindBy(xpath = "//select[@required]")
    private List<WebElement> productDropdownMenu;

    @FindBy(xpath = "//button[contains(@class,'save-data')]")
    private WebElement saveDataButton;

    @FindBy(xpath = "//label[@for='custom_purchase_link']")
    private WebElement customPurchaseLinkFieldLabel;

    @FindBy(xpath = "//input[@id='sales_disabled']/following-sibling::span")
    private WebElement salesToggleSlider;

    @FindBy(xpath = "//button[@data-popup-id='tags_popup-additional-settings-popup']")
    private WebElement tagsConfigureButton;

    @FindBy(xpath = "//input[@data-default='Dodaj tag']")
    private WebElement tagsInput;

    @FindBy(id = "save-tags_popup-additional-settings-popup")
    private WebElement tagsSaveButton;

    @FindBy(xpath = "//button[@data-popup-id='short_description_popup-additional-settings-popup']")
    private WebElement shortDescriptionConfigureButton;

    @FindBy(id = "short_description")
    private WebElement shortDescriptionTextarea;

    @FindBy(id = "save-short_description_popup-additional-settings-popup")
    private WebElement shortDescriptionSaveButton;

    @FindBy(xpath = "//a[text()='TestPackage']")
    private WebElement testPackageButton;

    @FindBy(xpath = "//tr[td/a[text()='TestPackage']]//td[contains(@class,'type-status')]/span")
    private WebElement salesStatus;

    @FindBy(xpath = "//div[contains(@id,'_addTag')]//input")
    private WebElement tagInputToClick;

    @FindBy(xpath = "//span[@class='tag']/span[contains(text(),'tagOne')]")
    private WebElement tagOne;

    @FindBy(xpath = "//span[@class='tag']/span[contains(text(),'tagTwo')]")
    private WebElement tagTwo;

    @FindBy(xpath = "//span[@class='tag']/span[contains(text(),'tagThree')]")
    private WebElement tagThree;

    /*****Operations on Web-elements*****/

    public void clickPackagesMainButton() {
        packagesMainButton.click();
    }

    public void clickTagsConfigureButton() {
        tagsConfigureButton.click();
    }

    public void clickAddPackageButton() {
        addPackageButton.click();
    }

    public void enterPackageName() {
        packageNameInput.clear();
        packageNameInput.sendKeys("TestPackage");
    }

    public void enterPackagePrice() {
        packagePriceInput.clear();
        packagePriceInput.sendKeys(packagePrice);
    }

    public void clickSaveAndEditButton() {
        saveAndEditButton.click();
    }

    public void clickPackageContentsButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",  packageContentsButton);
        packageContentsButton.click();
    }

    public void clickAddProductButton() {
        addProductButton.click();
    }

    public void selectProductsByVisibleText() {

        if (productDropdownMenu.size() >= 2) {

            Select firstSelect = new Select(productDropdownMenu.get(0));
            firstSelect.selectByVisibleText(productNameOne);

            Select secondSelect = new Select(productDropdownMenu.get(1));
            secondSelect.selectByVisibleText(productNameTwo);
        }
    }

    public void clickSaveDataButton() {
        saveDataButton.click();
    }

    public void clickTestPackageButtonToEdit() {
        testPackageButton.click();
    }

    public boolean createPackageVerification() {

        boolean status = false;

        List<WebElement> correctPackages = driver.findElements(By.xpath("//a[text()='TestPackage']"));
        if (!correctPackages.isEmpty()) {
            status = true;
        }
        return status;
    }

    public boolean isCustomPurchaseLinkDisplayedVerification() {

        boolean status = false;

        if (customPurchaseLinkFieldLabel.isDisplayed()) {
            status = true;
        }
        return status;
    }

    public void clickSalesToggleSlider() {
        salesToggleSlider.click();
    }

    public boolean isSalesOn() {

        boolean status = false;

        if (salesStatus.getAttribute("class").contains("status--on")) {
            status = true;
        }
        return status;
    }

    public void enterTags() {

            tagsInput.sendKeys("tagOne");
            tagsInput.sendKeys(Keys.ENTER);

            tagsInput.sendKeys("tagTwo");
            tagsInput.sendKeys(Keys.ENTER);

            tagsInput.sendKeys("tagThree");
            tagsInput.sendKeys(Keys.ENTER);

    }

    public void clickTagsToInput() {
        tagInputToClick.click();
    }

    public void clickTagsSaveButton() {
        tagsSaveButton.click();
    }

    public void clickShortDescriptionConfigureButton() {
        shortDescriptionConfigureButton.click();
    }

    public void clickShortDescriptionSaveButton() {
        shortDescriptionSaveButton.click();
    }

    public void enterTextIntoShortDescriptionTextarea() {
        shortDescriptionTextarea.clear();
        shortDescriptionTextarea.sendKeys(shortDescription);
    }

    public String getDisplayedTags(String @NonNull ... tags) {
        String pageSource = driver.getPageSource();
        StringBuilder displayed = new StringBuilder();

        for (String tag : tags) {
            if (pageSource.contains(tag)) {
                displayed.append(tag).append(",");
            }
        }

        if (displayed.length() > 0) {
            displayed.setLength(displayed.length() - 1);
        }

        return displayed.toString();
    }

    public boolean isShortDescriptionCorrect() {

        boolean status = false;

        if (shortDescriptionTextarea.getText().equals(shortDescription)) {
            status = true;
        }

        return status;
    }

    public String getExpectedTagsForTestPackage() {
        return "tagOne,tagTwo,tagThree";
    }

}

