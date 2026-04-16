package Nandhu;

public class Sample {
	
	public static void main(String[] args) 
	{
				A c = new C();
				B b=(B)c;
				A a = new A();
				C c1=(C)a;
	}

}
class A
{
	void a()
	{
		System.out.println("Class A");
	}
}
class B extends A
{
	void b()
	{
		System.out.println("Class B");
	}
}
class C extends A
{
	void c()
	{
		System.out.println("Class c");
	}
}