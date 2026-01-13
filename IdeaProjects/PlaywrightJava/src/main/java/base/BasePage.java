package base;


import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BasePage {

    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    // ---------- Navigation ----------
    public void navigate(String url) {
        page.navigate(url);
    }

    public String getTitle() {
        return page.title();
    }

    // ---------- Actions ----------
    public void click(String locator) {
        page.click(locator);
    }

    public void type(String locator, String value) {
        page.fill(locator, value);
    }

    public void pressKey(String key) {
        page.keyboard().press(key);
    }

    public void clearAndType(String locator, String value) {
        page.fill(locator, "");
        page.fill(locator, value);
    }

    // ---------- Validations ----------
    public boolean isVisible(String locator) {
        return page.isVisible(locator);
    }

    public String getText(String locator) {
        return page.textContent(locator);
    }

    // ---------- Waits ----------
    public void waitForElement(String locator) {
        page.waitForSelector(locator);
    }

    public void waitForTimeout(int millis) {
        page.waitForTimeout(millis);
    }

    // ---------- Dropdown ----------
    public void selectByText(String locator, String text) {
        page.selectOption(locator, text);
    }

    // ---------- Screenshot ----------
    public byte[] takeScreenshot() {
        return page.screenshot();
    }

    public void selectbyroleplaceholder (String placehold,String value){
        Locator input = page.getByPlaceholder(placehold);
        input.click();
        input.fill(value);

        page.keyboard().press("ArrowDown");
        page.keyboard().press("Enter");
       // page.waitForTimeout(500);

    }

    public void selectbyxpath(String xpath){
         page.locator(xpath).first().click();
    }
}



