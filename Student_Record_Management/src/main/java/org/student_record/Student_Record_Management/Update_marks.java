package org.student_record.Student_Record_Management;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.student_record.Student_Record_Management.entity.Students;
import org.student_record.Student_Record_Management.utility.HibernateUtility;




public class Update_marks {
	public void updateMarks() {
	SessionFactory factory = HibernateUtility.getsessionfactory();

	Session session = factory.openSession();

	Transaction transaction = session.beginTransaction();

	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Student Id");
	int Student_id = sc.nextInt();
	sc.nextLine();

	Students s1 = session.find(Students.class,Student_id);

	System.out.println("Enter Updated marks");
	int marks=sc.nextInt();
	s1.setMarks(marks);

	transaction.commit();

	session.close();

}}
