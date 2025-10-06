package com.tester;

import java.util.*;

import com.Services.StsServiceimpl;
import com.Services.StudentService;
import com.StudentException.StdinfoException;

public class StudentApp {
public static void main(String[] args) {
	try(Scanner sc=new Scanner(System.in)){
		//ArrayList<Student1>list=new ArrayList<>();
		StudentService service=new StsServiceimpl();
		int ch;
		do {
			System.out.println("Menu: 1.Admission of Student\n 2.Cancel Admission \n 3.Display Details\n");
			System.out.println("Enter the choice:");
			ch=sc.nextInt();
			try {
			switch(ch){
			case 1:System.out.println("Enter the Details: Std name,email,marks\n,course(JAVA, DBT, PYTHON , MERN, WEB_JAVA,DEV_OPS\r\n"
					+ ",Admission_date(yyyy-mm-dd)\n");
				service.AdmitStd(sc.next(),sc.next(), sc.nextInt(), sc.next(), sc.next());
			break;
			
			case 2:
				System.out.println("Enter the Email of Student you want to cancel Admission");
				service.CancelAdm(sc.next());
				break;
			case 3: 
				System.out.println("The Details of Student Given Below:");
					service.display();
				break;
				
			case 4:
				System.out.println("Enter the Email you want to Search:");
				service.SerarchbyEmail(sc.next());
				break;
			case 0:System.out.println("Thank You!!!!");
			break;
			default:System.out.println("You Enter Invalid Choice!!!");
				break;
			}
			}catch(StdinfoException e) {
				System.out.println(e.getMessage());
			}
			
		}while(ch!=0);
	}
}
}
