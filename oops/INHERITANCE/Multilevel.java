package INHERITANCE;

class Class1 
{
	void fun_class1()
	{
		System.out.println("Hello from class 1");
	}
}

class Class2 extends Class1
{
        void fun_class2()
        {
                System.out.println("Hello from class 2");
        }
}

class Class3 extends Class2 
{
        void fun_class3()
        {
                System.out.println("Hello from class 3");
        }
}

public class Multilevel  
{
	public static void main (String args[])
	{
	        Class3 c3 = new Class3();
		c3.fun_class1();
		c3.fun_class2();
		c3.fun_class3();
	}
}
