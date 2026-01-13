package pages;

import base.BasePage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class GreenKartConfirmationPage extends BasePage {
    public GreenKartConfirmationPage(Page page) {
        super(page);
    }

    private Locator choosecountrydropdown(){
        return page.locator("select");
    }

    public Locator checkbutton(){
        return page.locator("input[type='checkbox']");
    }

    public Locator proceedbutton(){
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Proceed"));
    }

    //Actions

    public void selcountry(String country){

        choosecountrydropdown().selectOption(country);

    }


}
