package com.studentapp.util;

public class ValidationUtil {

    // NAME VALIDATION
//    public static boolean isValidName(String name) {
//
//        // Step 1: null or empty check
//        if (name == null || name.trim().isEmpty()) {
//            return false;
//        }
//
//        // Step 2: only letters and spaces allowed
//        if (!name.matches("^[A-Za-z ]+$")) {
//            return false;
//        }

//        return true;
//    }
	
	public static boolean isValidName(String name) {

	    // null check
	    if (name == null) {
	        return false;
	    }

	    // remove leading and trailing spaces
	    name = name.trim();

	    // empty check
	    if (name.isEmpty()) {
	        return false;
	    }

	    // first character must be a letter
	    if (!Character.isLetter(name.charAt(0))) {
	        return false;
	    }

	    // every character must be letter or space
	    for (int i = 0; i < name.length(); i++) {
	        char ch = name.charAt(i);

	        if (!Character.isLetter(ch) && ch != ' ') {
	            return false;
	        }
	    }

	    return true; // all rules passed
	}


    // AGE VALIDATION
    public static boolean isValidAge(int age) {
        return age > 0;
    }

    // EMAIL VALIDATION
    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.com$");
    }

    // MARKS VALIDATION
    public static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }
}
