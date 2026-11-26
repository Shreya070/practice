package practicei;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
class Employee{
	int id;
	String name;
	long salary;
		Employee(int id,String name,long salary)
	{
		this.id=id;
		this.name=name;
		this.salary =salary;
	}	
	public double getSalary() {
		return salary;
	}
	@Override
	public String toString() {
		return id+" "+name+" "+salary;
	}	
}
public class SortEmployee {
	public static void main(String[] args) {
		List<Employee> emp = Arrays.asList(new Employee(1,"sh",675000),
				new Employee(2,"sh",275000),
				new Employee(3,"sh",175000));
		emp.stream().sorted(Comparator.comparing(Employee::getSalary)).
		forEach(System.out::println);
	}
	

}
