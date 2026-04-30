package INHERITANCE;

interface int1
{
	void sings();
	void sleeps();
}

interface int2
{
	void sings();
	void eats();
}
	
class C1 implements int1, int2
{
	@Override
	public void sings()
	{
		System.out.println("i sing");
	}
	@Override
	public void eats()
	{
		System.out.println("I eat");
	}
	@Override
	public void sleeps()
	{
		System.out.println("I sleep");
	}
}

public class Interface_
{
	public static void main (String args[])
	{
		
		C1 c = new C1();
		c.sings();
		c.eats();
	}
}
		
