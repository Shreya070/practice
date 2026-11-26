package javapra;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class StudentList {
    public static void main(String[] args) throws IOException {
        var path = Path.of("C:\\Eclipse\\New folder\\eclipse_project\\A\\src\\javapra\\student.txt");
    	if(!Files.exists(path))
    	{
    		Files.write(path,List.of("Rahul","shreys","rashi"));
    		System.out.println("File created");
    	}
 
        var students = Files.readAllLines(path).stream()
                            .map(String::strip)
                            .filter(s -> !s.isEmpty())
                            .collect(Collectors.toList());
 
        students.forEach(System.out::println);
        System.out.println("Total Students: " + students.size());
    }
}