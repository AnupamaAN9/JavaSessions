package OOPS_Interface_Webdriver;

public interface WebDriver  extends SearchContext{
	
	public void findElement(String locator);
	
	public void get(String url);
	
	public String getTitle();
	
	public void click();
	
	public void sendKeys(String value);
	
	public void quit();

}
