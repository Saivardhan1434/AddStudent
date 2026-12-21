   
class AddStudent{
	
	int roll;
	String name;
	String branch;
	public int rollNo;
	
	@Override
	public String toString() {
		return "AddStundent[rollNo="+rollNo+",name="+name+",branch="+branch+"]";
	}

	public void getDetails() {
		// TODO Auto-generated method stub
		
	}
	
}
public class Student {

	public static void main(String[] args) {
	AddStudent rahul=new AddStudent();
	rahul.rollNo=12;
	rahul.name="rahul";
	rahul.branch="CSE";
	
	System.out.println(rahul);
	System.out.println(rahul.rollNo);
	System.out.println(rahul.name);
	System.out.println(rahul.branch);

	
	AddStudent shiva=new AddStudent();
	shiva.rollNo=21;
	shiva.name="shiva";
	shiva.branch="CSE";
	
	System.out.println(shiva);
	System.out.println(shiva.rollNo);
	System.out.println(shiva.name);
	System.out.println(shiva.branch);

	

	}

}
