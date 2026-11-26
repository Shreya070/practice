package practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

	class Employeess {
		int id;
		String name;

		public Employeess(int id, String name) {
			this.id = id;
			this.name = name;
		}

		public String toString() {
			return id + " " + name;
		}
	}

	public class Empl {
		public static void main(String[] args) {
			ArrayList<Employeess> e = new ArrayList<>();

			e.add(new Employeess(2, "saadi"));
			e.add(new Employeess(1, "aadii"));

			for (Employeess em : e) {
				System.out.println(em);
			}
			Collections.sort(e, new Comparator<Employeess>() {
				public int compare(Employeess e1, Employeess e2) {
					return e1.name.compareTo(e2.name);
				}
			});
			for (Employeess em : e) {
				System.out.println(em);
			}
		}
	}


