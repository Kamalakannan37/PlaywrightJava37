package pages;

import base.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class GreenkartHomepage  extends BasePage {




    public GreenkartHomepage(Page page) {
        super(page);
    }


    private Locator searchbox(){
        return page.getByPlaceholder("Search for Vegetables and Fruits");
    }


    public Locator searchbutton(){
        return page.locator("//button[@class=\"search-button\"]");
    }


    public Locator addbutton() {

       return page.locator("//h4[contains(text(),'Brocolli - 1 Kg')]//parent::div//button");

    }

    public Locator incrementer() {

        return page.locator("//h4[contains(text(),'Brocolli - 1 Kg')]//parent::div//a/following-sibling::a");

    }

    public Locator product(String name) {

        return page.locator("//h4[contains(text(),"+"'"+name+"'"+")]//parent::div");

    }

    public Locator cartimage() {

        return page.getByAltText("Cart");

    }

    public Locator proceedtocheckout() {

        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("PROCEED TO CHECKOUT"));

    }



    //actions

    public void searchproduct(String productname){
        searchbox().fill(productname);
    }


    public void addtocart() throws InterruptedException {
        product("Brocolli - 1 Kg").hover();
        incrementer().click();
        addbutton().click();
        cartimage().click();
        proceedtocheckout().click();
    }
}
