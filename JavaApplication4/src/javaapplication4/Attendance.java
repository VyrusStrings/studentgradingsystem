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
public class Attendance implements Serializable{
  private int std_id;  
  private String course_code;
  private String att_perc;
  
  public Attendance(int std_id, String course_code, String att_perc) {
        this.std_id = std_id;
        this.course_code = course_code;
        this.att_perc = att_perc;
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
   public String getAtt_perc() {
        return att_perc;
    }

    public void setAtt_perc(String att_perc) {
        this.att_perc = att_perc;
    }
}




