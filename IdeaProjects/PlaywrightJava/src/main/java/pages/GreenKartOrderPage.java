package pages;

import base.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class GreenKartOrderPage extends BasePage {
    public GreenKartOrderPage(Page page) {
        super(page);
    }

    public Locator placeorderbutton (){

        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Place Order"));
    }


    //actions

}
