package oops;

class Fake
{
	int x = 10 ;
	int y = 20 ;
	Fake()
	{
	 this.x = x;
	 this.y = y;

	} 
	Fake(int w)
	{
		this.x = w;
	}
	
	Fake(int num1, int num2)
	{
		this.x = num1;
		this.y = num2;  
	}
	
}


public class Cons {
    public static void main(String args[])
    {
	Fake f = new Fake(10);
	Fake g = new Fake(30,40);
	Fake h = new Fake();
	System.out.println(f.x+f.y);
	System.out.println(g.x+g.y);
	System.out.println(h.x+h.y);
    }
}
