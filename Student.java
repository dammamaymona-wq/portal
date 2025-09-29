/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package myprojectone.portal;
import java.util.*;
/**
 *
 * @author Hp
 */
public class Student {
    private int id;
    private String name;
    private int year;
//    private double grades;
    private String major;
    private ArrayGrade grades; // ليست خاصة بالعلامات

    public Student(int id, String name, int year, String major) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.major = major;
        this.grades = new ArrayGrade();
    }

    public int getId() {
        return id;
    }

    public ArrayGrade getGrades() {
        return grades;
    }

    public void setGrades(ArrayGrade grades) {
        this.grades = grades;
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

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }
    
    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
    
    public void addgrade(int grades){
        
    }
    public double calculateGPA(){
        double avg = grades.average();

        if (avg >= 90) return 4.0;
        else if (avg >= 80) return 3.0;
        else if (avg >= 70) return 2.0;
        else if (avg >= 60) return 1.0;
        else return 0.0;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", name=" + name + ", year=" + year + ", major=" + major + ", grades=" + grades + '}';
    }
    
    public void enterGradesFromUser() {
        Scanner sc = new Scanner(System.in);
        System.out.print("كم عدد المواد للطالب " + name + " ؟ ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("ادخل علامة المادة " + i + ": ");
            double g = sc.nextDouble();
            addGrade(g);
        }
    }
    
    
}
    


    


   
    
