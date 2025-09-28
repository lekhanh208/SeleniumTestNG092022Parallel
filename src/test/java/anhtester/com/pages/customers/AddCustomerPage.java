package anhtester.com.pages.customers;

import anhtester.com.keywords.WebUI;
import static anhtester.com.keywords.WebUI.*;

import org.openqa.selenium.*;

public class AddCustomerPage extends CustomersPage {

    private String PAGE_URL = "https://crm.anhtester.com/admin/clients/client";
    private String PAGE_TEXT = "Customer Details";

    public By tabCustomerDetail = By.xpath("//a[@href='#contact_info']");
    public By company = By.xpath("//input[@id='company']");
    public By vat = By.xpath("//input[@id='vat']");
    public By phonenumber = By.xpath("//input[@id='phonenumber']");
    public By website = By.xpath("//input[@id='website']");
    public By groups = By.xpath("//button[@data-id='groups_in[]']");
    public By inputGroups = By.xpath("//input[@aria-controls='bs-select-1']");
    public By currency = By.xpath("//button[@data-id='default_currency']");
    public By inputCurrency = By.xpath("//input[@aria-controls='bs-select-2']");
    public By language = By.xpath("//button[@data-id='default_language']");
    public By address = By.xpath("//textarea[@id='address']");
    public By city = By.xpath("//input[@id='city']");
    public By state = By.xpath("//input[@id='state']");
    public By zipcode = By.xpath("//input[@id='zip']");
    public By country = By.xpath("//button[@data-id='country']");
    public By inputCountry = By.xpath("//input[@aria-controls='bs-select-4']");
    private By saveBtn = By.xpath("//button[@class='btn btn-primary only-save customer-form-submiter']");

//    public AddCustomerPage() {
//        super();
//    }


    public void selectGroups(String groupName){
        clickElement(groups);
        getElement(inputGroups).sendKeys(groupName, Keys.ENTER);
        clickElement(groups);
    }

    public void AddDataNewCustomer(String CUSTOMER_NAME){
        waitForPageLoaded();
        setText(company, CUSTOMER_NAME);
        setText(vat, "10");
        setText(phonenumber, "123456");
        setText(website, "https://crm.anhtester.com");
        selectGroups("Gold");
        clickElement(currency);
        getElement(inputCurrency).sendKeys("USD", Keys.ENTER);

        scrollToEnd();

        setText(address, "Viet Nam");
        setText(city, "HCM");
        setText(state, "HCM");
        setText(zipcode, "001");

        clickElement(country);
        getElement(inputCountry).sendKeys("Vietnam", Keys.ENTER);

        clickElement(saveBtn);
        waitForPageLoaded();


    }

}
