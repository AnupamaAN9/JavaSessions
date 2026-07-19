package OOPS_Abstract;

public class LoginPage extends page {

	@Override
	public void title() {
		System.out.println("LP-- Title");
	}

	@Override
	public void url() {
		System.out.println("LP--url");
	}
	
	
	public void forgotPwd() {
		System.out.println("LP--forgot pwd");
	}

}
