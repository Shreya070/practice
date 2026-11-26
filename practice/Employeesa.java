package practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Employeesab {
	int sal;
	String name;

	public Employeesab(int sal, String name) {

		this.sal = sal;
		this.name = name;
	}
//  public int getSal() {
//	return sal;
//  }
//  
//  public String getName() {
//	return name;
//  }

	@Override
	public String toString() {
		return "Employeesab [sal=" + sal + ", name=" + name + "]";
	}

}

public class Employeesa {
	public static void main(String[] args) {
		List<Employeesab> a = new ArrayList<Employeesab>();
		a.add(new Employeesab(1, "shreya"));
		a.add(new Employeesab(3, "rashi"));

		for (Employeesab e : a) {
			System.out.println(e);
		}
		Collections.sort(a, new Comparator<Employeesab>() {
			public int compare(Employeesab e1, Employeesab e2) {
				return e1.name.compareTo(e2.name);
			}
		});
		for (Employeesab e : a) {
			System.out.println(e);
		}
	}
}