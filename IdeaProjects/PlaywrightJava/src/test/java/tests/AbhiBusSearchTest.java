package tests;


import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AbhiBusHomePage;
import test1.BaseTest;



public class AbhiBusSearchTest extends BaseTest {

    @Test
    public void searchBusTest() {

        AbhiBusHomePage home = new AbhiBusHomePage(page);

        home.enterFromCity("Hyderabad");
        home.enterToCity("Bangalore");
        page.getByPlaceholder("Onward Journey Date").click();
        page.locator("//div[@class='container date ']//a[@data-date='31']").click();
        home.clicksearch();

        Assert.assertTrue(page.title().contains("Bus"));
    }
}