package pages;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfDocument;
import com.itextpdf.text.pdf.PdfWriter;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class LinkedlnPage {

    WebDriver driver;
    WebDriverWait wait;

    public LinkedlnPage(WebDriver driver){
        this.driver=driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "username")
    private WebElement emailField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//*[@id=\"root\"]/div[2]/div[2]/div[1]/header/div/div/div/div[2]/div/div")
    private WebElement searchButton;

    @FindBy(xpath = "//*[@id=\":r3:\"]")
    private WebElement search_input;

    @FindBy(xpath = "//*[@id=\":r1k:\"]/a/div/div/div")
    private WebElement resultButton;

    @FindBy(css = "button[aria-label='İşletmelere özel']")
    private WebElement isletmelereOzelButton;

    @FindBy(linkText = "Şirket Sayfası Oluştur")
    private WebElement sirketSayfasiOlusturLink;

    @FindBy(xpath = "//button[.//span[text()='Şirket']]")
    private WebElement sirketButton;

    @FindBy(id = "single-line-text-form-component-urn-li-fsu-pageCreationFormItem-NAME")
    private WebElement sirketAdiInput;

    @FindBy(id = "single-line-text-form-component-urn-li-fsu-pageCreationFormItem-UNIVERSAL-NAME")
    private WebElement linkedinAdresInput;

    @FindBy(id = "urn:li:fsu_pageCreationFormItem:TERMS_AND_CONDITIONS-0")
    private WebElement termsCheckbox;

    @FindBy(xpath = "//button[contains(text(), 'Paylaşım yap')]")
    private WebElement postButton;

    @FindBy(xpath = "//div[@role='textbox']")
    private WebElement postTextArea;

    @FindBy(xpath = "//button[contains(@aria-label,'Paylaş')]")
    private WebElement sharePostButton;

    @FindBy(xpath = "//span[text()='Settings']")
    private WebElement settingsButton;

    @FindBy(xpath = "//button[contains(text(),'Delete Page')]")
    private WebElement deletePageButton;

    @FindBy(xpath = "//button[contains(text(),'Confirm')]")
    private WebElement confirmDeleteButton;

    private void createPDF(List<String> lines, String fileName) {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();
            for (String line : lines) {
                document.add(new Paragraph(line));
            }
        } catch (DocumentException | FileNotFoundException e) {
            e.printStackTrace();
        } finally {
            document.close();
        }
        System.out.println("PDF başarıyla oluşturuldu: " + fileName);
    }

    public void loggedInToLinkedIn() {

        wait.until(ExpectedConditions.visibilityOf(emailField)).sendKeys("deneme@gmail.com");

        wait.until(ExpectedConditions.visibilityOf(passwordField)).sendKeys("deneme");

        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

    }

    public void createANewCompanyPage() {

        wait.until(ExpectedConditions.elementToBeClickable(isletmelereOzelButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(sirketSayfasiOlusturLink)).click();
        wait.until(ExpectedConditions.elementToBeClickable(sirketButton)).click();

        wait.until(ExpectedConditions.elementToBeClickable(sirketAdiInput))
                .sendKeys("TestCompanyAutomation");

        wait.until(ExpectedConditions.elementToBeClickable(linkedinAdresInput))
                .sendKeys("testcompanyautomation123");


        wait.until(ExpectedConditions.elementToBeClickable(termsCheckbox))
                .click();

        // create company page
//        wait.until(ExpectedConditions.elementToBeClickable(createButton))
//                .click();
    }


    public void postAMessageOnTheCompanyPage() {

        wait.until(ExpectedConditions.elementToBeClickable(postButton)).click();

        wait.until(ExpectedConditions.visibilityOf(postTextArea))
                .sendKeys("Automation test post");

        wait.until(ExpectedConditions.elementToBeClickable(sharePostButton))
                .click();
    }

    public void deleteTheCompanyPage(){

        wait.until(ExpectedConditions.elementToBeClickable(settingsButton)).click();

        wait.until(ExpectedConditions.elementToBeClickable(deletePageButton)).click();

        wait.until(ExpectedConditions.elementToBeClickable(confirmDeleteButton)).click();
    }

    public void searchFor(String keyword) {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        search_input.clear();
        search_input.sendKeys(keyword + Keys.ENTER);
    }

    public void saveAllResultsToPDF(List<String> keywords) {

        List<WebElement> profiles = driver.findElements(By.cssSelector("div[role='listitem']"));
        List<String> lines = new ArrayList<>();

        for (WebElement profile : profiles) {
            try {
                WebElement linkElement = profile.findElement(By.cssSelector("a[href*='linkedin.com/in/']"));
                String name = linkElement.getText();
                String url = linkElement.getAttribute("href");

                String title = "Null";
                for(String keyword : keywords){
                    try {
                        WebElement titleElement = profile.findElement(By.xpath(".//p[contains(text(), '" + keyword + "')]"));
                        title = keyword;
                        break;
                    } catch (Exception e){
                    }
                }

                lines.add(name + " – " + title + " – " + url);

            } catch (Exception e) {
                continue;
            }
        }

        createPDF(lines, "linkedin_results.pdf");
    }

}
