package OOPS_Encaptulation;

public class Browser {
	
	public void launchBrowser() {
		System.out.println("Launching browser..");
		checkBrowserVersion();
		checkBrowserOSVersion();
		interactWithOSServices();
		checkRAMSpace();
		System.out.println("Chrome broser launched..");
		
	}
	
	private void checkBrowserVersion() {
		System.out.println("checkBrowserVersion");
	}
	
	private void checkBrowserOSVersion() {
		System.out.println("checkBrowserOSVersion");
	}
	
	private void interactWithOSServices() {
		System.out.println("interactWithOSServices");
	}
	
	private void checkRAMSpace() {
		System.out.println("checkRAMSpace");
	}
	

}
