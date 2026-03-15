package com.studentapp.main;

import com.studentapp.dao.StudentDAO;

public class TestDelete {
	public static void main(String[] args) {
		StudentDAO dao = new StudentDAO();
		dao.deleteStudentById(102);

		
	}

}
