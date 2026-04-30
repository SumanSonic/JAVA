package oops;

// single inheritence 

class Class1 
{
	void class1_func()
	{
		System.out.println("hi from class 1");
	}
}

class Class2 extends Class1
{	
	void class2_func()
	{
		System.out.println("hi from class 2 ");
	}
}

public class Inherit
{
	public static void main(String args[])
	{
		Class2 c2 = new Class2();
		c2.class1_func();
		c2.class2_func();
	}
}
