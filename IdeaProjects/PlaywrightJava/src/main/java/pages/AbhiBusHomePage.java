package pages;

import base.BasePage;
import com.microsoft.playwright.Page;

public class AbhiBusHomePage extends BasePage {

    //private String fromCity = "#source";
    private String fromCity = "Leaving From";
    //private String toCity = "#destination";
    private String toCity = "Going To";
    //private String searchBtn = "button:text('Search')";

    private String searchBtn = "//div[@id=\"search-button\"]";


    public AbhiBusHomePage(Page page) {
        super(page);
    }

//    public void enterFromCity(String city) {
//        type(fromCity, city);
//        pressKey("Enter");
//    }

    public void enterFromCity(String city) {

        selectbyroleplaceholder(fromCity,city);

  }

    public void enterToCity(String city) {

        selectbyroleplaceholder(toCity,city);

    }

    public void clicksearch(){

        selectbyxpath(searchBtn);
    }






//    public void enterToCity(String city) {
//        type(toCity, city);
//        pressKey("Enter");
//    }
//
//    public void clickSearch() {
//        click(searchBtn);
//    }


}