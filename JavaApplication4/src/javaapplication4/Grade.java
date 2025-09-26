/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication4;

import java.io.Serializable;
/**
 *
 * @author makma
 */
public class Grade implements Serializable{
  private int std_id;  
  private String course_code;
  private String grade;
  
  public Grade(int std_id, String course_code, String grade) {
        this.std_id = std_id;
        this.course_code = course_code;
        this.grade = grade;
    }
  
  public int getStd_id() {
        return std_id;
    }

    public void setStd_id(int std_id) {
        this.std_id = std_id;
    }
  public String getCourse_code() {
        return course_code;
    }

    public void setCourse_code(String course_code) {
        this.course_code = course_code;
    }
   public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}


        