import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;

@Epic("Бродилка")
class ExampleTest extends BaseSetUp {
    @DisplayName("")
    @Test
    public void testList() {
        ArrayList<String> sport = new ArrayList<String>();
        sport.add("футбол");
        sport.add("лыжи");
        sport.add("баскет");
        System.out.println(sport.get(1));
        System.out.println(sport.size());
        System.out.println(sport.indexOf("лыжи"));
    }

    @DisplayName("Открыть Спорт")
    @Test
    public void testSport() {

        openRambler();
        openSport();
        checkSport();
        checkInput();
        checkCurrencies();
    }

    @DisplayName("Открыть страницу")
    @Test
    public void testO() {

        openRambler();
        openNews();
    }

    @DisplayName("Открыть другую страницу")
    @Test
    public void testSearch() throws InterruptedException {

        openRambler();
        sendCat();


    }

    public void openRambler() {
        driver.get("https://www.rambler.ru/");
        Allure.step("Открылась главная страница");
    }

    public void openNews() {
        driver.findElement(By.xpath("//span[text()=\"Новости\"]")).click();
        Allure.step("Открылись новости");
    }

    public void openSport() {
        driver.findElement(By.xpath("//span[text()=\"Ещё\"]")).click();
        driver.findElement(By.xpath("//*[@id=\"app\"]/header/div[2]/div/div/nav/div/div[1]/ul/li[3]/a")).click();

        Allure.step("Открылся Спорт");


    }

    public void sendCat() {
        driver.findElement(By.name("query")).click();
        driver.findElement(By.name("query")).sendKeys("Котики");
        driver.findElement(By.name("query")).sendKeys(Keys.ENTER);
        Allure.step("Котики нашлись");


    }

    public void checkSport() {
        String urlSport = driver.getCurrentUrl();
        Assertions.assertEquals(urlSport, "https://sport.rambler.ru/");
        Allure.step("Переход на спорт осуществлен");
    }


    public void checkInput() {
        driver.findElement(By.xpath("//*[@id=\"app\"]/header/div[3]/div/div[2]/form/label/span"));
        Allure.step("Отображается инпут");
    }

    public void checkCurrencies() {
        WebElement currency1 = driver.findElement(By.xpath("//*[@id='app']/header/div[3]/div/div[4]/a[1]/span[1]"));
        WebElement currency2 = driver.findElement(By.xpath("//*[@id='app']/header/div[3]/div/div[4]/a[2]/span[1]"));
        Allure.step("USD и EUR отображаются");

    }

}


