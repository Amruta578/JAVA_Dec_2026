public class Employee{
	int id;
	String name;
	
	public Employee(int id, String name){     //constructor
		this.id = id;
		this.name = name;
		
		if(id>1)
			System.out.println("Inside if block");
		else
			
		System.out.println("...............");
	}
	
	public static Employee printDetails(){
		return new Employee(23, "Amruta");
	}
	
	public static void main(String[] args){
		Employee e = Employee.printDetails();
		System.out.println(e.id +"  "+e.name);
	}
}