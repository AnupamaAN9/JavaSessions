package OOPS_Inheritance;

public class CarTest {

	public static void main(String[] args) {
		
		BMW b=new BMW();
		
		b.refuel();//Inherited from Car
		b.stop();//Inherited from Car 
		b.start();//Overridden method
		b.autoParking();//Independent method of BMW
		BMW.wheels();// Static 
		b.engine();
		
		
		//Top casting
		Car c=new BMW();//child object can be refered by parent class ref var
		c.start();
		c.stop();
		c.engine();
	
		Car.wheels();
		
		//down casting
		//BMW b1=new Car();//ClassCastException
		
		Vehicle v1=new BMW();
		v1.engine();
		
		
		
		
		
		
		
		
		
		

	}

}
