package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.*;
import utils.DriverManager;

public class SearchProductDetailSteps {
    LoginPage loginPage = new LoginPage(DriverManager.getApp());

    HomePage homePage = new HomePage(DriverManager.getApp());
    ListingPage listingPage = new ListingPage(DriverManager.getApp());
    FilterPage filterPage = new FilterPage(DriverManager.getApp());

    ProductDetailPage productDetailPage = new ProductDetailPage(DriverManager.getApp());


    @Given("Kullanici {string} text gorurse loginsiz devam et")
    public void isVisibleTextClickButton(String text) {
        if(loginPage.isWelcomeTextVisible(text)) {
            loginPage.clickContinueWithoutRegister();
        }

    }

    @When("Arama kutusuna {string} yaz ve ara")
    public void searchText(String string)  {
        homePage.productSearch(string);
    }

    @And("{string} butonuna tikla")
    public void clickFilterButton(String text) {
        listingPage.scrollFilterText(text);
        listingPage.filterButtonClick(text);

    }

    @And("Filtrele {string} degerleri sec")
    public void filterValue(String expectedText) {
        filterPage.filterValueClick(expectedText);

    }

    @Then("Urunleri gor butonuna tikla")
    public void clickProductsViewButton() {
        filterPage.setProductsViewButton();
    }

    @And("Siralama seceneklerinden {string} seçeneğini sec")
    public void setSortTextCheckbox(String text) {
        listingPage.setSortButton();
        listingPage.setSortTextCheckbox(text);

    }

    @Then("Listeleme ekraninda {int} urune tikla")
    public void productCardClick(int index) {
        listingPage.productCardClick(index);
    }

    @And("Urun detay ekraninda saticiya git butonunun goruntulendigini dogrula")
    public void isSalesPersonButtonVisible() {
        productDetailPage.isSalesPersonButtonVisible();
    }

}
