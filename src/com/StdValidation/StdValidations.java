package com.StdValidation;

import java.time.LocalDate;
import java.util.List;

import com.StudentException.StdinfoException;
import com.core.Course;
import com.core.Student1;

public class StdValidations {
	public static Student1 ValidAllInputs(String name, String email, int marks, String course, String admdate,
			List<Student1> std) throws StdinfoException {
		checkfor_duplicateEmail(email, std);
		Course validmarks=parsevalidmarks(course,marks);
		return new Student1(name,email,marks,course,LocalDate.parse(admdate));
	}

	public static void checkfor_duplicateEmail(String email, List<Student1> list) throws StdinfoException {
		Student1 std = new Student1(email);
		if (list.contains(std)) {
			throw new StdinfoException("Duplivcate Email Detected!!");
		}
	}
	public static Course parsevalidmarks(String course,int marks)throws StdinfoException{
		Course validmarks=Course.valueOf(course.toUpperCase());
		if(validmarks.getMarks()>marks) {
			throw new StdinfoException("Your Score is Less to Enroll in this Course");
		}
		return validmarks;
	}
}
