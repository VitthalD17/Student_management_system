package com.Services;

import com.StudentException.StdinfoException;
import com.core.Student1;

public interface StudentService {
String AdmitStd(String name,String email,int marks,String course,String admdate)throws StdinfoException;

String CancelAdm(String email)throws StdinfoException;
void display()throws StdinfoException;
Student1 SerarchbyEmail(String email)throws StdinfoException;
//void sortById()throws StdinfoException;
}
