package vote.pack;
import java.util.*;
class Voter
{
	private int id;
	private String name;
	private int age;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
}
class VoterMachine
{
	public void acceptVoters(Voter v[])
	{
		for(int i=0;i<v.length;i++)
		{
			if(v[i].getAge()>=18)
			{
				System.out.println(v[i].getId()+"\t"+v[i].getName()+"\t"+v[i].getAge());
			}
			
		}
		
	}
}
public class VoterApplication {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		VoterMachine vm=new VoterMachine();
		Voter v[]=new Voter[5];
		for(int i=0;i<v.length;i++)
		{
			v[i]=new Voter();
			System.out.println("Enter the id , name , age :");
			int id=sc.nextInt();
			sc.nextLine();
			String name=sc.nextLine();
			int age=sc.nextInt();
			
			v[i].setId(id);
			v[i].setName(name);
			v[i].setAge(age);
		}
		System.out.println("Display Eligiable student:");
		vm.acceptVoters(v);

	}

}
