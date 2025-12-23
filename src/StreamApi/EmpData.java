package StreamApi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmpData {
	
	
	int id ;
	String name;
	String Dep;
  double	Salary;
  
  
  
  
  
  
  

	public EmpData() {
	super();
	// TODO Auto-generated constructor stub
}








	public EmpData(int id, String name, String dep, double salary) {
	super();
	this.id = id;
	this.name = name;
	Dep = dep;
	Salary = salary;
}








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








public String getDep() {
	return Dep;
}








public void setDep(String dep) {
	Dep = dep;
}








public double getSalary() {
	return Salary;
}








public void setSalary(double salary) {
	Salary = salary;
}



public String getUpperCaseName() {
    return name.toUpperCase();
}




	public static void main(String[] args) {
		
		
		
	
		List<EmpData>  obji=  new ArrayList<>();
		
		
		obji.add( new EmpData(0, "Ram", "IT", 2000));
		
		obji.add( new EmpData(1, "Raj", "ADMIN", 4000));
		
		obji.add( new EmpData(2, "Aavi", "IT", 9000));
		
		obji.add( new EmpData(3, "Shiva", "ADMIN", 8000));


		
		
		System.out.println(obji.stream()
				.collect(Collectors.groupingBy(
						EmpData::getDep,Collectors.counting()
						
						))
				
				
				
				);
		//this is Example one 
	
/*	
		List<Integer> num=Arrays.asList(10,20,30,40,50,60,80,70,10,30,1,20,60,40,30);
		
		
List<Integer>  gerterValues	=num.stream()
	.filter(n->n>20)
	.sorted(Comparator.reverseOrder())
	
	.distinct()
	

	.collect(Collectors.toList());

		
		
		System.out.println(gerterValues);
		
		
*/
	}








	@Override
	public String toString() {
		return "EmpData [id=" + id + ", name=" + name + ", Dep=" + Dep + ", Salary=" + Salary + ", getId()=" + getId()
				+ ", getName()=" + getName() + ", getDep()=" + getDep() + ", getSalary()=" + getSalary()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}

}
// master update
