package OOPS_Abstract;

public abstract class page {

	// We can not create object of abstract class
	// may have some abstarct method

	public abstract void title();

	public abstract void url();

	// can have non-abstract method

	public void timeout() {
		System.out.println("page--time out");
	}

	public static final void logo() {
		System.out.println("Page logo");
	}

}
