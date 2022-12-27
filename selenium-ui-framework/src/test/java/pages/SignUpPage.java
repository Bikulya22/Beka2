package pages;

import com.google.j2objc.annotations.Weak;
import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class SignUpPage extends BasePage{

    @FindBy(xpath = "//[text()='Sign Up Here']")
    WebElement signUpBtn;
    @FindBy(xpath = "//strong[text()='Title']")
    WebElement titleTitleSignUpPage1;
    @FindBy(id= "title")
    WebElement selectTitleOptions;
    @FindBy(xpath = "//input[@id='firstname']")
    WebElement firstNaneInput;
    @FindBy(xpath = "//input[@id='lastName']")
    WebElement lastName;
    @FindBy(xpath = "//div[@class='form-check-inline form-check']//label[2]//input[@id='gende']")
    WebElement gender;
    @FindBy(xpath = "//input[@id='dob']")
    WebElement dobInput;
    @FindBy(xpath = "//input[@id='ssn']")
    WebElement ssnInput;
    @FindBy(xpath = "//input[@id='emailAddress']")
    WebElement emailInput;
    @FindBy(xpath = "//input[@id='password']")
    WebElement password;
    @FindBy(xpath = "//input[@id='confirmPassword']")
    WebElement confirmPassword;
    @FindBy(xpath = "//button[text()='Next']")
    WebElement nextBtn;

    @FindBy(xpath = "//strong[text()='Address']")
    WebElement addressTitleSignUpPage2;

    @FindBy(xpath = "//input[@id='address']")
    WebElement addressInput;

    @FindBy(xpath = "//input[@id='locality']")
    WebElement localityInput;
    @FindBy(xpath = "//input[@id='region']")
    WebElement regionInput;

    @FindBy(xpath = "//input[@id='postalCode']")
    WebElement postalCodeInput;

    @FindBy(xpath = "//input[@id='country']")
    WebElement countryInput;

    @FindBy(xpath = "//input[@id='homePhone']")
    WebElement homePhoneInput;

    @FindBy(xpath = "//input[@id='mobilePhone']")
    WebElement mobilePhoneInput;

    @FindBy(xpath = "//input[@id='workPhone']")
    WebElement workPhoneInput;

    @FindBy(xpath = "//input[@id='agree-terms']")
    WebElement agreeToTermsCheckBox;
    @FindBy(xpath = "//button[text()='Register']")
    WebElement registrationBtn;


    public void verifyUserOnSignUpPage() {
        Assert.assertTrue("user is not on the first page of Sign Up Page", titleTitleSignUpPage1.isDisplayed());
    }
    public void userIsClickingSignUpBtn(){
            signUpBtn.click();

    }
    public void fillOutFieldsOnPage(){
        Select options = new Select(selectTitleOptions);
        options.selectByVisibleText("Mrs.");
        firstNaneInput.sendKeys("Janny");
        lastName.sendKeys("Jack");
        gender.click();
        dobInput.sendKeys("10/03/1990");
        ssnInput.sendKeys("223-33-2233");
        emailInput.sendKeys("jannyandjack@gmail.com");
        password.sendKeys("Begaiym");
        confirmPassword.sendKeys("Begaiym");
    }
    public void clickOnNextButton(){
        nextBtn.click();
    }
    public void verifyUserOnSignPage2(){
        Assert.assertTrue("User is not on the first page of Sign Up Page", addressTitleSignUpPage2.isDisplayed());
    }
    public void fillOutFieldsOnPage2(){
        addressInput.sendKeys("233 Lincoln st.");
        localityInput.sendKeys("Chicago");
        regionInput.sendKeys("IL");
        postalCodeInput.sendKeys("60060");
        countryInput.sendKeys("United States");
        homePhoneInput.sendKeys("312-212-2122");
        mobilePhoneInput.sendKeys("312-222-1111");
        workPhoneInput.sendKeys("312-444-4554");
        agreeToTermsCheckBox.click();
    }
    public void clickOnRegistrationBtn(){
        registrationBtn.click();
    }
    public void verifyRegistrationSuccessful(){
        Assert.assertTrue("User is not registered successful", registrationBtn.isDisplayed());
    }

}
