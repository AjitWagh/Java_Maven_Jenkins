package mypackage;

public class Program {
	
	public void addition() {
		int a,b,c;
		a=10;
		b=40;
		c=a+b;
		System.out.println("Addition="+c);
	}

	public void substraction() {
		int x,y,z;
		x=40;
		y=50;
		z=x-y;
		System.out.println("Substraction:"+z);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Program p = new Program();
		p.addition();

	}

}
