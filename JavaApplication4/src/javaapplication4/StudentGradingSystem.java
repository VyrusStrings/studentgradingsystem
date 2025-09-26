package javaapplication4;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import com.mysql.cj.protocol.Resultset;

/**
 *
 * @author Cem Yagli
 */
public class StudentGradingSystem {
  public static List students, grades, departments, courses, attendance;
  public static SimpleDateFormat fmt;
  public static Connection connection; 

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        students = new ArrayList();
        grades = new ArrayList();
        departments = new ArrayList();
        courses = new ArrayList();
        attendance = new ArrayList();
        
        fmt = new SimpleDateFormat("dd/MM/yyyy");
        
        //2- Defining the MySQL connection object
        try {
            connection = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/studentregsys","root", "");
        } catch (SQLException ex) {
          Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
//        create_students();
//        create_departments();
//        create_courses();
//        create_attendances();
//        create_grades();
        
        new Menu().setVisible(true);
        System.out.printf("\n");
    }

    
    
    public static Boolean check_student(int std_id){
      ResultSet res;
      String strSQL;
      Boolean ret=false;
      try {
            strSQL="select count(*) from students where students.std_id = ?";
            
            PreparedStatement prepStatement=connection.prepareStatement(strSQL); 
            prepStatement.setInt(1, std_id); 
            res = prepStatement.executeQuery();
            
            //Initiall res points to null, we need to advance it to the first record
            res.next();
            
            // if the first field value is > 0 then there is a record which
            // student id is equal to std_id
            if (res.getInt(1)>0) ret=true;
            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
    return ret; // returns true if found; returns false if not found
    }
    
    public static Boolean check_courses(int course_id){
      ResultSet res;
      String strSQL;
      Boolean ret=false;
      try {
            strSQL="select count(*) from courses where courses.course_id = ?";
            
            PreparedStatement prepStatement=connection.prepareStatement(strSQL); 
            prepStatement.setInt(1, course_id); 
            res = prepStatement.executeQuery();
            
            //Initiall res points to null, we need to advance it to the first record
            res.next();
            
            // if the first field value is > 0 then there is a record which
            // student id is equal to std_id
            if (res.getInt(1)>0) ret=true;
            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
    return ret; // returns true if found; returns false if not found
    }
    
      public static Boolean check_department(int dept_id){
      ResultSet res;
      String strSQL;
      Boolean ret=false;
      try {
            strSQL="select count(*) from departments where departments.dept_id = ?";
            
            PreparedStatement prepStatement=connection.prepareStatement(strSQL); 
            prepStatement.setInt(1, dept_id); 
            res = prepStatement.executeQuery();
            
            //Initiall res points to null, we need to advance it to the first record
            res.next();
            
            // if the first field value is > 0 then there is a record which
            // student id is equal to std_id
            if (res.getInt(1)>0) ret=true;
            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
    return ret; // returns true if found; returns false if not found
    }
      public static Boolean check_attendances(int std_id){
      ResultSet res;
      String strSQL;
      Boolean ret=false;
      try {
            strSQL="select count(*) from attendances where attendances.std_id = ?";
            
            PreparedStatement prepStatement=connection.prepareStatement(strSQL); 
            prepStatement.setInt(1, std_id); 
            res = prepStatement.executeQuery();
            
            //Initiall res points to null, we need to advance it to the first record
            res.next();
            
            // if the first field value is > 0 then there is a record which
            // student id is equal to std_id
            if (res.getInt(1)>0) ret=true;
            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
    return ret; // returns true if found; returns false if not found
    }
      public static Boolean check_grades(int std_id){
      ResultSet res;
      String strSQL;
      Boolean ret=false;
      try {
            strSQL="select count(*) from grades where grades.std_id = ?";
            
            PreparedStatement prepStatement=connection.prepareStatement(strSQL); 
            prepStatement.setInt(1, std_id); 
            res = prepStatement.executeQuery();
            
            //Initiall res points to null, we need to advance it to the first record
            res.next();
            
            // if the first field value is > 0 then there is a record which
            // student id is equal to std_id
            if (res.getInt(1)>0) ret=true;
            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
    return ret; // returns true if found; returns false if not found
    }
    
    
    
    public static void create_students() {       
        try {
            Statement std = StudentGradingSystem.connection.createStatement();
            std.executeUpdate("truncate students");
        } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        System.out.printf("\n Add_student()\n\n");
        
        add_student(1,"189222", "Ayse","Cengiz",'F',"Turkey",
                    strToGregorianCalendar("28/03/2002"));
        add_student(2,"193342","Philip","Udoye",'M',"Nigeria",
                    strToGregorianCalendar("16/09/2003"));
        add_student(3,"189931","Kemal","Salih",'M',"TRNC",
                    strToGregorianCalendar("17/05/2002"));
        add_student(4,"188883","Fathima","Mohammad",'F',"Syria",
                    strToGregorianCalendar("22/11/2001"));                
        add_student(5,"189447","Jasmin","Faruq",'F',"Egypt",
                    strToGregorianCalendar("19/02/2002"));        

        System.out.printf("\n List_student()\n\n");
        list_students();        
    }
        
//    public static void test_students() {
//        try {
//        System.out.printf("\n Tests for Class Student\n\n");
//        System.out.printf("\n Add_student()\n\n");
//        add_student(1, "116229", "Ali Huseyin", "Faisal", "Male", "Turkey", "19/06/1993");
//        add_student(2, "186731", "Ayse", "Kemaller", "Female", "Cyprus", "28/09/1998");
//        add_student(3, "168337", "Muhammad", "Fahrad", "Male", "Iran", "30/05/1996");
//        add_student(4, "189222", "Fatima", "Reshad", "Female", "Syria", "22/07/1998");
//        add_student(5, "199221", "Bahar", "Tunc", "Female", "Cyprus", "27/08/1995");
//        System.out.printf("\n List_student()\n\n");
//        list_students();
//        System.out.printf("\n Edit_student()\n\n");
//        edit_student(2, "186731", "Ayse", "Kemaller", "Female", "Turkey", "28/09/1998");
//        System.out.printf("\n List_student()\n\n");
//        list_students();
//        backup_student();
//        
//        System.out.printf("\n Delete_student(4)\n\n");
//        delete_student(4);
//        
//        System.out.printf("\n List_student()\n\n");
//        list_students();
//        
//        retrieve_student();
//        System.out.printf("\n List_student()\n\n");
//        list_students();
//        }
//        catch (IOException | ClassNotFoundException e) {
//            JOptionPane.showMessageDialog(null, "Error");
//                }
//    }
    
    public static void retrieve_student() throws IOException, ClassNotFoundException
    {
//     File infile  = new File("students.dat");
//     FileInputStream infilestream = new FileInputStream(infile);
//     ObjectInputStream inObjectStream = new ObjectInputStream(infilestream);
//     students = (ArrayList)inObjectStream.readObject();
//     
//     inObjectStream.close();
     
    }
    
        
    public static void backup_student() throws IOException
    {
     File outfile  = new File("students.dat");
     FileOutputStream outfilestream = new FileOutputStream(outfile);
     ObjectOutputStream outObjectStream = new ObjectOutputStream(outfilestream);
     
     outObjectStream.writeObject(students);
     outObjectStream.close();
     
    }
    
    public static void add_student(int std_id, String std_no, String std_name, String std_surname,
            char gender, String nationality, GregorianCalendar birthday) {
            try {
            
            String strSQL = "insert into students"+
                    "(std_id, std_no, std_name, std_surname, gender, "+
                    "nationality, birthday ) values "+
                    "(?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement prepStatement=            
                    connection.prepareStatement(strSQL); 
                    
                    prepStatement.setInt(1, std_id); 
                    prepStatement.setString(2, std_no); 
                    prepStatement.setString(3, std_name); 
                    prepStatement.setString(4, std_surname); 
                    prepStatement.setObject(5, gender, java.sql.Types.CHAR);
                    prepStatement.setString(6, nationality);
                    prepStatement.setObject(7, birthday.getTime(), java.sql.Types.DATE);
                    
                    prepStatement.executeUpdate();
                    
             } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
        /*        Student std =new Student(std_id, std_no, std_name, std_surname,
            gender, nationality, birthday);
            
            students.add(st);
        */ 
    }
    
    
      public static void edit_student(int std_id, String std_no, String std_name, 
                               String std_surname, char gender, 
                               String nationality, GregorianCalendar birthday) {


        try {
            String strSQL="update students set std_no=?, std_name=?, "+
                          "std_surname=?, gender=?, nationality=?, "+
                          "birthday=? where std_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(7, std_id); 
            prepStatement.setString(1, std_no); 
            prepStatement.setString(2, std_name); 
            prepStatement.setString(3, std_surname); 
            prepStatement.setObject(4, gender, java.sql.Types.CHAR);
            prepStatement.setString(5, nationality);
            prepStatement.setObject(6, birthday.getTime(), java.sql.Types.DATE);
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }

//      Student std=null;
//      Boolean found=false;
//      Iterator <Student> itr = students.iterator();
//      while (itr.hasNext()) {
//          std = itr.next(); 
//          if(std_id==std.getStd_id()) {
//              found=true;
//              break;
//          }
//      }
//      if (found) {
//          std.setStd_no(std_no);
//          std.setStd_name(std_name);
//          std.setStd_surname(std_surname);
//          std.setNationality(nationality);
//          std.setGender(gender);
//          std.setBirthday(birthday);
//      }
      }
              public static GregorianCalendar strToGregorianCalendar(String stDate){
        GregorianCalendar bdate;
        
        bdate = new GregorianCalendar(
                Integer.parseInt(stDate.substring(6,10)),
                Integer.parseInt(stDate.substring(3,5))-1,
                Integer.parseInt(stDate.substring(0,2)));
        return bdate;       
    }

public static void delete_student(int std_id) {
         try {
            String strSQL="delete from students where std_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(1, std_id); 
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
         
//      Student std=null;
//      Boolean found=false;
//      Iterator <Student> itr = students.iterator();
//      while (itr.hasNext()) {
//          std = itr.next(); 
//          if(std_id==(std.getStd_id())) {
//              found=true;
//              break;
//          }
//      }
//      if (found) students.remove(std);
//      }
}
    
    public static void draw_line(int num) {
        String ln="";
        for (int i=0; i<num; i++) ln+="=";
        System.out.printf("\n"+ln);
    }
    
    public static void list_students() {
      Student std;
      ResultSet res;
      String strSQL, gender, birthday;
      Iterator <Student> itr = students.iterator();
      System.out.printf("\n%2s %10s %15s %15s %10s %12s %12s",
              "Id", "Student No","Std. Name", "Std. Surname", 
              "Gender","Nationality", "Birthday");
        draw_line(79);
        
      while (itr.hasNext()) {
          std = itr.next(); 
          fmt.setCalendar(std.getBirthday());
          System.out.printf("\n%2d %10s %15s %15s %10s %12s %12s", 
              std.getStd_id(), std.getStd_no(), 
              std.getStd_name(), std.getStd_surname(),
              std.getGender(), std.getNationality(), 
              fmt.format(std.getBirthday().getTime()));
      }
      draw_line(79);
            try {
            strSQL="select * from students";
            Statement statement =
                    connection.createStatement();
             res = statement.executeQuery(strSQL);
             while (res.next()){
                   if (res.getString("gender").equalsIgnoreCase("F"))
                   gender = "Female"; else gender="Male";
                   
                   birthday = fmt.format(res.getDate("birthday"));
                   System.out.printf("\n%10d %10s %15s %15s %10s %12s %12s",
              res.getInt("std_id"), res.getString("std_no"), 
              res.getString("std_name"), res.getString("std_surname"),
              gender, res.getString("nationality"), birthday);  
             }
                    
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
      
      
        
    }
//    
    public static void create_departments() {
        
         try {
            Statement dep = StudentGradingSystem.connection.createStatement();
            dep.executeUpdate("truncate departments");
        } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        add_department(1, "Information Technology");
        add_department(2, "Toursm");
        add_department(3, "Architecture");
        add_department(4, "Business");
        add_department(5, "Aviation");
        System.out.printf("\n List_departments()\n\n");
        list_department();
    }
    
    public static void retrieve_department() throws IOException, ClassNotFoundException
    {
//     File infile  = new File("departments.dat");
//     FileInputStream infilestream = new FileInputStream(infile);
//     ObjectInputStream inObjectStream = new ObjectInputStream(infilestream);
//     departments = (ArrayList)inObjectStream.readObject();
//     
//     inObjectStream.close();
     
    }
    public static void backup_department() throws IOException
    {
     File outfile  = new File("departments.dat");
     FileOutputStream outfilestream = new FileOutputStream(outfile);
     ObjectOutputStream outObjectStream = new ObjectOutputStream(outfilestream);
     
     outObjectStream.writeObject(departments);
     outObjectStream.close();
     
    }
    
    public static void add_department(int dept_id, String dept_name) {
//            Department dep =new Department(dept_id, dept_name);
//            departments.add(dep);
            
            try {
            
            String strSQL = "INSERT INTO departments (dept_id, dept_name) VALUES (?, ?)";
            
            PreparedStatement prepStatement= connection.prepareStatement(strSQL); 
                    
                    prepStatement.setInt(1, dept_id); 
                    prepStatement.setString(2, dept_name);
                    
                    prepStatement.executeUpdate();
                    
             } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
      public static void edit_department(int dept_id, String dept_name) {
          
          
        try {
            String strSQL="UPDATE departments set dept_name=? where dept_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(2, dept_id); 
            prepStatement.setString(1, dept_name);
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
        
//      Department dep=null;
//      Boolean found=false;
//      Iterator <Department> itr = departments.iterator();
//      while (itr.hasNext()) {
//          dep = itr.next(); 
//          if(dept_id==dep.getDept_id()) {
//              found=true;
//              break;
//          }
//      }
//      if (found) {
//          dep.setDept_name(dept_name);
//          dep.setDept_id(dept_id);
//      }
      }

public static void delete_department(int dept_id) {
    
     try {
            String strSQL="delete from departments where dept_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(1, dept_id); 
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
}
//      Department dep=null;
//      Boolean found=false;
//      Iterator <Department> itr = departments.iterator();
//      while (itr.hasNext()) {
//          dep = itr.next(); 
//          if(dept_id==(dep.getDept_id())) {
//              found=true;
//              break;
//          }
//      }
//      if (found) departments.remove(dep);
//      }
    
//    public static void draw_line(int num) {
//        String ln="";
//        for (int i=0; i<num; i++) ln+="=";
//        System.out.printf("\n"+ln);
//    }
    
    public static void list_department() {
      Department dep;
      ResultSet res;
      String strSQL;
      Iterator <Department> itr = departments.iterator();
      System.out.printf("\n%2s %10s",
              "Department Id", "Department Name");
        draw_line(79);
        
      while (itr.hasNext()) {
          dep = itr.next(); 
          System.out.printf("\n%2d %10s", 
              dep.getDept_id(), dep.getDept_name());
      }
      draw_line(79);
      
      try {
            strSQL="select * from departments";
            Statement statement =
                    connection.createStatement();
             res = statement.executeQuery(strSQL);
             while (res.next()){
                   System.out.printf("\n%10d %10s",
              res.getInt("dept_id"), res.getString("dept_name"));  
             }
                    
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
        
    }
    
    public static void create_courses() {
        try {
            Statement c = StudentGradingSystem.connection.createStatement();
            c.executeUpdate("truncate courses");
        } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
        add_course(1, 35, "ITEC314", "Java");
        add_course(2, 35, "ITEC315", "Desgn");
        System.out.printf("\n List_courses()\n\n");
        list_course();
    }
    
    public static void retrieve_course() throws IOException, ClassNotFoundException
    {
//     File infile  = new File("courses.dat");
//     FileInputStream infilestream = new FileInputStream(infile);
//     ObjectInputStream inObjectStream = new ObjectInputStream(infilestream);
//     courses = (ArrayList)inObjectStream.readObject();
//     
//     inObjectStream.close();
     
    }
    public static void backup_course() throws IOException
    {
     File outfile  = new File("courses.dat");
     FileOutputStream outfilestream = new FileOutputStream(outfile);
     ObjectOutputStream outObjectStream = new ObjectOutputStream(outfilestream);
     
     outObjectStream.writeObject(courses);
     outObjectStream.close();
     
    }
    
    public static void add_course(int course_id, int dept_id, String course_code, String course_name) {
//            Course c =new Course(course_id, dept_id, course_code, course_name);
//            courses.add(c);
            
        try {
            
            String strSQL = "INSERT INTO courses (course_id, dept_id, course_code, course_name) VALUES (?, ?, ?, ?)";
            
            PreparedStatement prepStatement= connection.prepareStatement(strSQL); 
                    
                    prepStatement.setInt(1, course_id); 
                    prepStatement.setInt(2, dept_id);
                    prepStatement.setString(3, course_code);
                    prepStatement.setString(4, course_name);
                    
                    prepStatement.executeUpdate();
                    
             } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
      public static void edit_course(int course_id, int dept_id, String course_code, String course_name) {
//      Course c=null;
//      Boolean found=false;
//      Iterator <Course> itr = courses.iterator();
//      while (itr.hasNext()) {
//          c = itr.next(); 
//          if(course_id==c.getCourse_id()) {
//              found=true;
//              break;
//          }
//      }
//      if (found) {
//          c.setCourse_id(course_id);
//          c.setDept_id(dept_id);
//          c.setCourse_code(course_code);
//          c.setCourse_name(course_name);
//      }
      
       try {
            String strSQL="update courses set dept_id=?, course_code=?, course_name=? where course_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(4, course_id); 
            prepStatement.setInt(1, dept_id); 
            prepStatement.setString(2, course_code);
            prepStatement.setString(3, course_name);
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
      }

public static void delete_course(int course_id) {
//      Course c=null;
//      Boolean found=false;
//      Iterator <Course> itr = courses.iterator();
//      while (itr.hasNext()) {
//          c = itr.next(); 
//          if(course_id==(c.getCourse_id())) {
//              found=true;
//              break;
//          }
//      }
//      if (found) courses.remove(c);
//      }


     try {
            String strSQL="delete from courses where course_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(1, course_id); 
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
}
    
//    public static void draw_line(int num) {
//        String ln="";
//        for (int i=0; i<num; i++) ln+="=";
//        System.out.printf("\n"+ln);
//    }
    
    public static void list_course() {
      Course c;
      ResultSet res;
      String strSQL;
      Iterator <Course> itr = courses.iterator();
      System.out.printf("\n%2s %10s %10s %10s",
              "Course Id", "Department Id", "Course Code", "Course Name");
        draw_line(79);
        
      while (itr.hasNext()) {
          c = itr.next(); 
          System.out.printf("\n%2d %10s %10s %10s" , 
              c.getCourse_id(), c.getDept_id(), c.getCourse_code(), c.getCourse_name());
      }
      draw_line(79);
      
            try {
            strSQL="select * from courses";
            Statement statement =
                    connection.createStatement();
             res = statement.executeQuery(strSQL);
             while (res.next()){
                   System.out.printf("\n%2d %2s %10s %10s",
              res.getInt("course_id"),res.getInt("dept_id") , res.getString("course_code"), res.getString("course_name"));  
             }
                    
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
        
    }
    
        public static void create_attendances() {
             try {
            Statement c = StudentGradingSystem.connection.createStatement();
            c.executeUpdate("truncate attendances");
        } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
            
        add_attendance(19700453, "ITEC314", "80%");
        add_attendance(21243193, "ITEC315", "65%");        
        System.out.printf("\n List_student()\n\n");
        list_attendance();
        
        
    }
    
    public static void retrieve_attendance() throws IOException, ClassNotFoundException
    {
//     File infile  = new File("attendances.dat");
//     FileInputStream infilestream = new FileInputStream(infile);
//     ObjectInputStream inObjectStream = new ObjectInputStream(infilestream);
//     attendance = (ArrayList)inObjectStream.readObject();
//     
//     inObjectStream.close();
     
    }
    public static void backup_attendance() throws IOException
    {
     File outfile  = new File("attendances.dat");
     FileOutputStream outfilestream = new FileOutputStream(outfile);
     ObjectOutputStream outObjectStream = new ObjectOutputStream(outfilestream);
     
     outObjectStream.writeObject(attendance);
     outObjectStream.close();
     
    }
    
    public static void add_attendance(int std_id, String course_code, String att_perc) {
//            Attendance att =new Attendance(std_id, course_code, att_perc);
//            attendance.add(att);

try {
            
            String strSQL = "INSERT INTO attendances (std_id, course_code, att_perc) VALUES (?, ?, ?)";
            
            PreparedStatement prepStatement= connection.prepareStatement(strSQL); 
                    
                    prepStatement.setInt(1, std_id); 
                    prepStatement.setString(2, course_code);
                    prepStatement.setString(3, att_perc);
                    
                    prepStatement.executeUpdate();
                    
             } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
      public static void edit_attendance(int std_id, String course_code, String att_perc) {
//      Attendance att=null;
//      Boolean found=false;
//      Iterator <Attendance> itr = attendance.iterator();
//      while (itr.hasNext()) {
//          att = itr.next(); 
//          if(std_id==att.getStd_id()) {
//              found=true;
//              break;
//          }
//      }
//      if (found) {
//          att.setAtt_perc(att_perc);
//          att.setCourse_code(course_code);
//          att.setStd_id(std_id);
//      }
      
             try {
            String strSQL="update attendances set course_code=?, att_perc=? where std_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(3, std_id);
            prepStatement.setString(1, course_code);
            prepStatement.setString(2, att_perc);
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
      }

public static void delete_attendance(int std_id) {
//      Attendance att=null;
//      Boolean found=false;
//      Iterator <Attendance> itr = attendance.iterator();
//      while (itr.hasNext()) {
//          att = itr.next(); 
//          if(std_id==(att.getStd_id())) {
//              found=true;
//              break;
//          }
//      }
//      if (found) attendance.remove(att);
           try {
            String strSQL="delete from attendances where std_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(1, std_id); 
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
      }
    
//    public static void draw_line(int num) {
//        String ln="";
//        for (int i=0; i<num; i++) ln+="=";
//        System.out.printf("\n"+ln);
//    }
    
    public static void list_attendance() {
      Attendance att;
      ResultSet res;
      String strSQL;
      Iterator <Attendance> itr = attendance.iterator();
      System.out.printf("\n%2s %10s %10s",
              "Student Number", "Course Code", "Attendance Percentage");
        draw_line(79);
        
      while (itr.hasNext()) {
          att = itr.next(); 
          System.out.printf("\n%2d %10s %10s" , 
              att.getStd_id(), att.getCourse_code(), att.getAtt_perc());
      }
      draw_line(79);
      
      try {
            strSQL="select * from attendances";
            Statement statement =
                    connection.createStatement();
             res = statement.executeQuery(strSQL);
             while (res.next()){
                   System.out.printf("\n%10d %10s %10s",
              res.getInt("std_id"), res.getString("course_code"), res.getString("att_perc"));  
             }
                    
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
        
    }
//    
    public static void create_grades() {
        
  try {
            Statement c = StudentGradingSystem.connection.createStatement();
            c.executeUpdate("truncate grades");
        } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
                
        add_grade(19700453, "ITEC314", "80%");
        add_grade(21243193, "ITEC315", "77%");        
        System.out.printf("\n List_student()\n\n");
        list_grade();

    }
    
    public static void retrieve_grade() throws IOException, ClassNotFoundException
    {
//     File infile  = new File("grades.dat");
//     FileInputStream infilestream = new FileInputStream(infile);
//     ObjectInputStream inObjectStream = new ObjectInputStream(infilestream);
//     grades = (ArrayList)inObjectStream.readObject();
//     
//     inObjectStream.close();
     
    }
    public static void backup_grade() throws IOException
    {
     File outfile  = new File("grades.dat");
     FileOutputStream outfilestream = new FileOutputStream(outfile);
     ObjectOutputStream outObjectStream = new ObjectOutputStream(outfilestream);
     
     outObjectStream.writeObject(grades);
     outObjectStream.close();
     
    }
    
    public static void add_grade(int std_id, String course_code, String grade) {
//            Grade grd=new Grade(std_id, course_code, grade);
//            grades.add(grd);

try {
            
            String strSQL = "INSERT INTO grades (std_id, course_code, grade) VALUES (?, ?, ?)";
            
            PreparedStatement prepStatement= connection.prepareStatement(strSQL); 
                    
                    prepStatement.setInt(1, std_id); 
                    prepStatement.setString(2, course_code);
                    prepStatement.setString(3, grade);
                    
                    prepStatement.executeUpdate();
                    
             } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
      public static void edit_grade(int std_id, String course_code, String grade) {
//      Grade grd=null;
//      Boolean found=false;
////      Iterator <Grade> itr = grades.iterator();
////      while (itr.hasNext()) {
////          grd = itr.next(); 
////          if(grade==grd.getGrade()) {
////              found=true;
////              break;
////          }
////      }
//found=StudentGradingSystem.check_grades(std_id);
//      if (found) {
//          grd.setGrade(grade);
//          grd.setCourse_code(course_code);
//          grd.setStd_id(std_id);
//      }
      try {
            String strSQL="update grades set course_code=?, grade=? where std_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(3, std_id);
            prepStatement.setString(1, course_code);
            prepStatement.setString(2, grade);
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
      }

public static void delete_grade(int std_id) {
//      Grade grd=null;
//      Boolean found=false;
//      Iterator <Grade> itr = grades.iterator();
//      while (itr.hasNext()) {
//          grd = itr.next(); 
//          if(std_id==(grd.getStd_id())) {
//              found=true;
//              break;
//          }
//      }
//      if (found) grades.remove(grd);
           try {
            String strSQL="delete from grades where std_id=?";
            PreparedStatement prepStatement =
                    connection.prepareStatement(strSQL);

            prepStatement.setInt(1, std_id); 
                    
            prepStatement.executeUpdate();            
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
      }
    
//    public static void draw_line(int num) {
//        String ln="";
//        for (int i=0; i<num; i++) ln+="=";
//        System.out.printf("\n"+ln);
//    }
    
    public static void list_grade() {
      Grade grd;
      ResultSet res;
      String strSQL;
      Iterator <Grade> itr = grades.iterator();
      System.out.printf("\n%2s %10s %10s",
              "Student ID", "Course Code", "Grade");
        draw_line(79);
        
      while (itr.hasNext()) {
          grd = itr.next(); 
          System.out.printf("\n%2d %10s %10s" , 
              grd.getStd_id(), grd.getCourse_code(), grd.getGrade());
      }
      draw_line(79);
      
      try {
            strSQL="select * from grades";
            Statement statement =
                    connection.createStatement();
             res = statement.executeQuery(strSQL);
             while (res.next()){
                   System.out.printf("\n%10d %10s %10s",
              res.getInt("std_id"), res.getString("course_code"), res.getString("grade"));  
             }
                    
            } catch (SQLException ex) {
            Logger.getLogger(StudentGradingSystem.class.getName()).log(Level.SEVERE, null, ex);
            }
        
    }
}





