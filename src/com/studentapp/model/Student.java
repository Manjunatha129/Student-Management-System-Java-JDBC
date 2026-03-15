package com.studentapp.model;

/*
 * Student Model Class
 * Only holds data (no database logic)
 */
public class Student {

    private int id;
    private String name;
    private int age;
    private String email;
    private String course;
    private int marks;

    // No-argument constructor
   // public Student(String name, int age, String email, String course, int marks) {}
    
    public Student(String name,int age,String email,String course,int marks)    //parameterized constructor
	{
		this.name = name;
		this.age = age;
		this.email = email;
		this.course = course;
		this.marks = marks;
	}

    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }

    public int getMarks() {
        return marks;
    }
    public void setMarks(int marks) {
        this.marks = marks;
    }
}
