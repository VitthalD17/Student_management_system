package com.core;

public enum Course {
JAVA(75,10),DBT(76,10),PYTHON(78,12),MERN(80,14),WEB_JAVA(82,8),DEV_OPS(86,5);
	
	private int marks;
	private int Mcapacity;
	private Course(int marks,int Mcapacity) {
		this.marks=marks;
		this.Mcapacity=Mcapacity;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public int getMcapacity() {    
		return Mcapacity;
	}
	public void setMcapacity(int mcapacity) {
		Mcapacity = mcapacity;
	}
	
}
