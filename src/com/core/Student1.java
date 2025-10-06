package com.core;

import java.time.LocalDate;

public class Student1 {
private int id;
private String name;
private String email;
private int marks;
private Course course;
private LocalDate admdate;
private static int counter=258000;

public Student1()
{
	}

public Student1(String name,String email,int marks,String course,LocalDate admdate) {
	System.out.println("In Base Class Paramaterized Constructor");
	this.id=++counter;
	this.name=name;
	this.email=email;
	this.marks=marks;
	this.course=Course.valueOf(course.toUpperCase());
	this.admdate=admdate;
}
public Student1(String email) {
	this.email=email;
}

public String toString() {
	return "{PRN:"+id+",Name:"+name+",email:"+email+",Course"+course+",AdmiDate:"+admdate+"}";
}

public boolean equals(Object o) {
	if(o instanceof Student1) {
		//Student1 s=(Student1)o;
		return this.email.equals(((Student1)o).email);
	}
	return false;
}
public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}
}
