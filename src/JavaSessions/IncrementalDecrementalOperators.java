package JavaSessions;

public class IncrementalDecrementalOperators {

	public static void main(String[] args) {

		// 1. post incremental
		int a = 1;
		int b = a++;
		System.out.println(a);// 2
		System.out.println(b);// 1

		int m = -1;
		int n = m++;// post incremental

		System.out.println(m);// 0
		System.out.println(n);// -1

		// pre incremental

		int p = 1;
		int q = ++p;

		System.out.println(p);// 2
		System.out.println(q);// 2

		int c = -99;
		int d = ++c;

		System.out.println(c);// -98
		System.out.println(d);// -98

		// post decremantal

		int r = 2;
		int s = r--;

		System.out.println(r);// 1
		System.out.println(s);// 2

		// pre decremental

		int e = 2;
		int f = --e;

		System.out.println(e);// 1
		System.out.println(f);// 1

		int v = 2;

		System.out.println(v++);
		System.out.println(v);

	}

}
