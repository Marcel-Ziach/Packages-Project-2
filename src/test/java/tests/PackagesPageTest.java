package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.PackagesPage;

public class PackagesPageTest extends TestBase {

    private PackagesPage packagesPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        packagesPage = new PackagesPage(driver);
    }

    @Test (priority = 10, enabled = true, description = "Creates a package with needed specifications.")
    public void createNewPackageVerification() throws InterruptedException {

        packagesPage.clickPackagesMainButton();
        packagesPage.clickAddPackageButton();
        packagesPage.enterPackageName();
        packagesPage.enterPackagePrice();
        packagesPage.clickSaveAndEditButton();
        packagesPage.clickSalesToggleSlider();
        packagesPage.clickTagsConfigureButton();
        packagesPage.clickTagsToInput();
        packagesPage.enterTags();
        packagesPage.clickTagsSaveButton();
        packagesPage.clickShortDescriptionConfigureButton();
        packagesPage.enterTextIntoShortDescriptionTextarea();
        packagesPage.clickShortDescriptionSaveButton();
        packagesPage.clickPackageContentsButton();
        packagesPage.clickAddProductButton();
        packagesPage.clickAddProductButton();
        packagesPage.selectProductsByVisibleText();
        packagesPage.clickSaveDataButton();
        packagesPage.clickPackagesMainButton();

        Assert.assertTrue(packagesPage.createPackageVerification(), "Package not created correctly. Test Package not visible.");
    }

    @Test (priority = 20, enabled = true, description = "Verifies the existence of the Custom Purchase Field Label.", dependsOnMethods = {"createNewPackageVerification"})
    public void isCustomPurchaseLinkDisplayed() throws InterruptedException {

        packagesPage.clickPackagesMainButton();
        packagesPage.clickTestPackageButtonToEdit();

        Assert.assertTrue(packagesPage.isCustomPurchaseLinkDisplayedVerification(), "Custom Purchase Link Field Label not displayed");
    }

    @Test (priority = 30, enabled = true, description = "Verifies if Sales are turned on.", dependsOnMethods = {"createNewPackageVerification"})
    public void toggleSalesOnVerification() throws InterruptedException {

        packagesPage.clickPackagesMainButton();

        Assert.assertTrue(packagesPage.isSalesOn(), "Sales are not turned on");
    }

    @Test (priority = 40, enabled = true, description = "Verifies whether Tags are correct.", dependsOnMethods = {"createNewPackageVerification"})
    public void areTagsCorrectVerification() throws InterruptedException {

        packagesPage.clickPackagesMainButton();
        packagesPage.clickTestPackageButtonToEdit();
        packagesPage.clickTagsConfigureButton();

        String actualTags = packagesPage.getDisplayedTags("tagOne", "tagTwo", "tagThree");
        String expectedTags = packagesPage.getExpectedTagsForTestPackage();

        Assert.assertEquals(actualTags, expectedTags, "Displayed tags do not match expected tags!");
    }

    @Test (priority = 50, enabled = true, description = "Verifies whether the Short Description is correct.", dependsOnMethods = {"createNewPackageVerification"})
    public void isShortDescriptionCorrectVerification() throws InterruptedException {

        packagesPage.clickPackagesMainButton();
        packagesPage.clickTestPackageButtonToEdit();
        packagesPage.clickShortDescriptionConfigureButton();

        Assert.assertTrue(packagesPage.isShortDescriptionCorrect(), "Short description is not correct!");
    }

}
