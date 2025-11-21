package org.student_record.Student_Record_Management;

import java.util.Scanner;

import org.student_record.Student_Record_Management.utility.HibernateUtility;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
     System.out.println("Student Record Management:");
     System.out.println("Choose an option:" +"\n1.Add student Record" + "\n2.View all Student" +"\n3.Update student by marks" +"\n4.Delete Student" + "\n5.Exit");
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter a choice");
     int choice=sc.nextInt();
     switch(choice) {
     case 1:
    	 Add_Student_Record as=new Add_Student_Record();
    	 as.addStudent();
    	 break;
     case 2:
    	 View_all_Student vs=new View_all_Student();
    	 vs.viewStudent();
    	 break;
    	 
     case 3:
    	 Update_marks um=new Update_marks();
    	 um.updateMarks();
    	 break;
     case 4:
     Delete_Student ds=new Delete_Student();
     ds.deleteStudent();
     break;
     case 5:
    	 System.out.println("Exiting program.");
    	 System.exit(0);
    	 break;
    	 default:
    		 System.out.println("Enter invalid input");
     
     }
    }
}
