package com.Student;
import com.Student.*;

public class test_student {
	public static void main (String args[]) {
		Student s1 = new Student("Vivek", "AI", 78, 29);
		System.out.println("The name of the student is " + s1.Name);
		Student rs = new reegular_student("Vivek", "AI", 78, 29, 90, "H - 703"); 
		Student hs = new hostel_student("Vivek", "AI", 78, 29, 90, "H - 703", "arya", 239);
		rs.display_info(); // parent class fn
		rs.payfee();
		hs.payfee();
		s1.search(45);
		s1.search(5, "yuvi");
		s1.search(45, "Yuvi", 45000, "D");
	}
}
