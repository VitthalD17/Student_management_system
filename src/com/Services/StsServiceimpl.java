package com.Services;

import java.util.ArrayList;
import java.util.Collections;

import com.StdValidation.StdValidations;
import com.StudentException.StdinfoException;
import com.core.Student1;

public class StsServiceimpl implements StudentService {
ArrayList<Student1>list=new ArrayList<>();
	@Override
	public String AdmitStd(String name, String email, int marks, String course, String admdate)
			throws StdinfoException {
	Student1 std=StdValidations.ValidAllInputs(name, email, marks, course, admdate, list);
	list.add(std);
		return null;
	}
	@Override
	public String CancelAdm(String email) throws StdinfoException {
		Student1 std=new Student1(email);
		if(list.contains(std)) {
			list.remove(std);
			return "The Admission of Given Student Cancelled!!!!";
		}
		else 
			throw new StdinfoException("The Given Student not Present our System");
			
	}
	@Override
	public void display()throws StdinfoException {
		if(list.isEmpty()) {
			throw new StdinfoException("There is no Record Present in our System");
		}
		else {
		for(Student1 s:list) {
			System.out.println(s);
		}
		}
	}
	@Override
	public Student1 SerarchbyEmail(String email) throws StdinfoException {
		Student1 std=new Student1(email);
		if(!list.contains(std)) {
			throw new StdinfoException("There is no Student Present of this Email");
	}
		else {
			for(Student1 s:list) {
				if(s.equals(std)) {
					System.out.println(s);
				}
			}
		}
		return null;
		}
	

}
