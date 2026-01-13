package tests;

import org.testng.annotations.Test;
import pages.GreenKartConfirmationPage;
import pages.GreenKartOrderPage;
import pages.GreenkartHomepage;
import test1.BaseTest;

public class greenkartTest extends BaseTest {



    public void searchproducttest() {
        GreenkartHomepage gh = new GreenkartHomepage(page);
        page.locator(".products").waitFor();
        gh.searchproduct("Brocolli ");
        gh.searchbutton().click();



    }

    @Test
    public void addproducts() throws InterruptedException {
        GreenkartHomepage gh = new GreenkartHomepage(page);
        GreenKartOrderPage ghh = new GreenKartOrderPage(page);
        GreenKartConfirmationPage ghhh = new GreenKartConfirmationPage(page);
        //page.locator(".products").waitFor();
        gh.addtocart();
        ghh.placeorderbutton().click();
        ghhh.selcountry("Angola");
        ghhh.checkbutton().click();
        ghhh.proceedbutton().click();





    }



}
