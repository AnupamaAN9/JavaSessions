package OOPS_Abstract;

public class TestPage {

	public static void main(String[] args) {
		
	
	LoginPage lp=new LoginPage();
	
	lp.title();
	lp.url();
	lp.timeout();
	LoginPage.logo();
	lp.forgotPwd();
	
	//Top casting
	page p=new LoginPage();//reference type check
	p.title();
	
	
	}
}
