package com.Student;

public class Student {
	protected String Name;
	protected String Dpt_name;
	int roll_no;
	public int age;
	float cgpa;
	
	public Student (String Name, String Dpt_name, int roll_no, int age) {
		this.Name =  Name;
		this.Dpt_name = Dpt_name;
		this.roll_no = roll_no;
		this.age = age;
	}
	
	public Student () {
		this.Name =  null;
		this.Dpt_name = null;
		this.roll_no = 0;
		this.age = 0;
	}
	
	public void studying(int hours) {
	}
	
	public void read_write () {
		System.out.println("The student" + Name + "can read and write");
	}
	
	public void display_info () {
		System.out.println("Student's name is " + Name + " and his/her age is " + age + " he/she is from the department " + Dpt_name + " and his/her roll no is " + roll_no + " he/she got a cgpa score of " + cgpa);
	}
	
	public static void main(String args[]) {
		Student std1 = new Student("yuvi", "cse AI", 291, 23);
		Student std2 = new Student();
		
		std1.display_info();
		std2.display_info();
	}
}
