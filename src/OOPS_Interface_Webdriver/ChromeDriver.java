package OOPS_Interface_Webdriver;

public class ChromeDriver implements WebDriver {

	public ChromeDriver() {

		System.out.println("Launch google chrome..");

	}

	@Override
	public void findElement(String locator) {
		System.out.println("Find the element usimg : " + locator);
	}

	@Override
	public void get(String url) {
		System.out.println("launch url with : " + url);
	}

	@Override
	public String getTitle() {
		return "title of the page";
	}

	@Override
	public void click() {
		System.out.println("Click on the element");
	}

	@Override
	public void sendKeys(String value) {
		System.out.println("send the value : "+value );
	}

	@Override
	public void quit() {
		System.out.println("quit browser");
	}

}
