package practice;

import java.util.ArrayList;

class Employ {
	int id;
	String name;

	public Employ(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public String toString() {
		return id + " " + name;
	}
}

public class Emp {
	public static void main(String[] args) {
		ArrayList<Employ> e = new ArrayList<>();

		e.add(new Employ(1, "shreya"));
		e.add(new Employ(2, "a"));

		for (Employ em : e) {
			System.out.println(em);
		}
	}
}
