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
	
	public void payfee () {
		System.out.println("The Student paid his tuition fee");
	}
	
	public void payfee(int amt) {
		System.out.println("Helloooo function overloading.");
	}
	
	public void search (int roll) {
		System.out.println("searching by roll no");
	} 
	
	public void search (int roll, String name) {
		System.out.println("searching by roll no and name");
	} 
	
	public void search (int roll, String name, int fee) {
		System.out.println("searching by roll no and name and fee");
	} 
	
	public void search (int roll, String name, int fee, String x) {
		System.out.println("searching by roll no and name and fee and class section");
	} 
}
