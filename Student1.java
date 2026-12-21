class StudentAdd{
	
	int rollNo;
	String name;
	String branch;
	
	
	public void getDetails() {
		
		System.out.println("from object "+ this.rollNo);
		System.out.println(" from class getDetails");
		
	}
	
	
	@Override
	public String toString() {
		return "AddStudent [rollNo=" + rollNo + ", name=" + name + ", branch=" + branch + "]";
	}

	
	public StudentAdd(int rollNo, String name, String branch) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.branch = branch;
	}
	
}







public class Student1 {

	public static void main(String[] args) {

		StudentAdd raju = new StudentAdd(12,"raju","CSE");
		
		System.out.println("============================");
		System.out.println(raju);
		System.out.println(raju.name);
		System.out.println(raju.rollNo);
		System.out.println(raju.branch);
		raju.getDetails();
		
		
		
		StudentAdd rahul = new StudentAdd(21,"rahul","CSE");
		System.out.println("============================");

		System.out.println(rahul);
		System.out.println(rahul.name);
		System.out.println(rahul.rollNo);
		System.out.println(rahul.branch);
		rahul.getDetails();
		
		
		StudentAdd raj = new StudentAdd(22,"raj","CSE");
		System.out.println("============================");

		
		System.out.println(raj);
		System.out.println(raj.name);
		System.out.println(raj.rollNo);
		System.out.println(raj.branch);
		raj.getDetails();
		
		
		StudentAdd rakesh = new StudentAdd(53,"rakesh","CSE");
		
		System.out.println("============================");

		System.out.println(rakesh);
		System.out.println(rakesh.name);
		System.out.println(rakesh.rollNo);
		System.out.println(rakesh.branch);
		rakesh.getDetails();
		
//			public AddStudent(int rollNo, String name, String branch) {

		System.out.println("============================");

		AddStudent rahil = new AddStudent();
		System.out.println("rahul"+rahul);
		
	}
}