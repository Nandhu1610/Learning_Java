package assignments;

//WAP to demonstrate encapsulation on int, String and double data types(make use of getters and setters)
public class Assignment42 
{
	private int age=18;
	private String name="Nandhini";
	private double wt=55.65;
	public int getAge()
	{
		return age;
	}
	public String getName()
	{
		return name;
	}
	public double getWt()
	{
		return wt;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public void setWt(double wt)
	{
		this.wt=wt;
	}
	public static void main(String[] args) 
	{
		Assignment42 a=new Assignment42();
		a.setAge(18);
		a.setName("Ram");
		a.setWt(77.25);
		System.out.println(a.getAge());
		System.out.println(a.getName());
		System.out.println(a.getWt());
	}

}
