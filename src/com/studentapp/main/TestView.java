package com.studentapp.main;

import com.studentapp.dao.StudentDAO;

public class TestView {
	
	public static void main(String[] args) {
		StudentDAO dao = new StudentDAO();
		dao.viewStudents();
	}

}
