/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication4;

/**
 *
 * @author makma
 */
import java.io.Serializable;
/**
 *
 * @author makma
 */
public class Course implements Serializable{
  private int course_id;  
  private int dept_id;
  private String course_code;
  private String course_name;
  
  public Course(int course_id, int dept_id, String course_code, String course_name) {
        this.course_id = course_id;
        this.dept_id = dept_id;
        this.course_code = course_code;
        this.course_name = course_name;
    }
  
  public int getCourse_id() {
        return course_id;
    }

    public void setCourse_id(int course_id) {
        this.course_id = course_id;
    }
  public int getDept_id() {
        return dept_id;
    }

    public void setDept_id(int dept_id) {
        this.dept_id = dept_id;
    }
  public String getCourse_code() {
        return course_code;
    }

    public void setCourse_code(String course_code) {
        this.course_code = course_code;
    }
      public String getCourse_name() {
        return course_name;
    }

    public void setCourse_name(String course_name) {
        this.course_name = course_name;
    }
}


