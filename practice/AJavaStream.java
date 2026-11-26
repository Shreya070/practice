package practice;

import java.util.ArrayList;
import java.util.List;

class PhoneNo {
	private String number;

	public PhoneNo(String number) {
		this.number = number;
	}

	public String getNumber() {
		return number;
	}

	@Override
	public String toString() {
		return "PhoneNo [number=" + number + "]";
	}
	
}

class Employee {
	private String name;
	private List<PhoneNo> phoneNumbers;

	public Employee(String name) {
		this.name = name;
		this.phoneNumbers = new ArrayList<>();
	}

	public void addPhoneNumber(PhoneNo phoneNo) {
		this.phoneNumbers.add(phoneNo);
	}

	public String getName() {
		return name;
	}

	public List<PhoneNo> getPhoneNumbers() {
		return phoneNumbers;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", phoneNumbers=" + phoneNumbers + "]";
	}
	
}

class Company {
	private String name;
	private List<Employee> employees;

	public Company(String name) {
		this.name = name;
		this.employees = new ArrayList<>();
	}

	public void addEmployee(Employee employee) {
		this.employees.add(employee);
	}

	public String getName() {
		return name;
	}

	public List<Employee> getEmployees() {
		return employees;
	}

	@Override
	public String toString() {
		return "Company [name=" + name + ", employees=" + employees + "]";
	}

	
}

public class AJavaStream {
	public static void main(String[] args) {

		PhoneNo phone1 = new PhoneNo("12345678");
		PhoneNo phone2 = new PhoneNo("98765432");
		PhoneNo phone3 = new PhoneNo("98765433");

		Employee employee1 = new Employee("shreya");
		employee1.addPhoneNumber(phone1);
		
		Employee employee2 = new Employee("rashi");
		employee2.addPhoneNumber(phone2);
		employee2.addPhoneNumber(phone3);
		System.out.println(employee1);

		Company company = new Company("capgemini");
		company.addEmployee(employee1);
		company.addEmployee(employee2);
		System.out.println(company);

		company.getEmployees().stream().filter(employee -> employee.getPhoneNumbers().stream()
				.anyMatch(phoneNo -> phoneNo.getNumber().equals("12345678"))).forEach(employee -> {
					System.out.println("Employee: " + employee.getName());
					employee.getPhoneNumbers()
							.forEach(phoneNo -> System.out.println("Phone No: " + phoneNo.getNumber()));
				});
	}
	
}