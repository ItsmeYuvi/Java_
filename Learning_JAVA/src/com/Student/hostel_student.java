package com.Student;

public class hostel_student extends reegular_student{
	String hostel_name;
	int room_no;
	public hostel_student(String Name, String Dpt_name, int roll_no, int age, int att, String class_room, String hostel_name, int room_no) {
		super(Name, Dpt_name, roll_no, age, att, class_room);
		this.hostel_name = hostel_name;
		this.room_no=room_no;
	}
	public void payfee () {
		System.out.println("The hostel Student paid his tuition fee");
	}
	
	public void payfee(int amt) {
		System.out.println("Helloooo function overloading.");
	}
	
}
