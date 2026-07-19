package JavaSessions;

public class ArrayConcept {

	public static void main(String[] args) {

		int i[]=new int[4];
		
		i[0]=10;
		i[1]=20;
		i[2]=30;
		i[3]=40;
		//i[4]=50;//ArrayIndexOutOfBound exception
		
		System.out.println(i.length);
		//System.out.println(i[4]);//ArrayIndexOutOfBound exception
		
		for(int p=0;p<i.length;p++) {
			System.out.println(i[p]);
		}
		
		//for each
		for(Integer k : i) {
			System.out.println(k);
		}
		
		//double array
		double d[]=new double[2];
		
		d[0]=12.33;
		d[1]=100;
		System.out.println(d[1]);//100.0
		
		//Char array
		char c[]=new char[1];
		c[0]='e';
		
		System.out.println(c[0]);
		
		//String
		
		String s[]=new String[3];
		
		s[0]="Anupama";
		s[1]="Kala";
		s[2]="Leelamma";
		
		for(int g=0;g<s.length;g++) {
			System.out.println(s[g]);
		}
		
		for(String name:s) {
			System.out.println(name);
		}
		
		//Object Array
		
		Object o[]=new Object[4];
		
		o[0]="Anu";
		o[1]= 34;
		o[2]='f';
		o[3]=60.5;
		
		
		for(Object Emp : o) {
			System.out.println(Emp);
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
