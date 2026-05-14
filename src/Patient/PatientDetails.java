package Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PatientDetails extends User{
	
	public static Scanner scn=new Scanner(System.in);
	
	public static int dept_id;
	public static int patient_id;

		private String name;
		private String email;
		private String password;
		private String dateofbirth;
		private int age;
		
		public String getEmail() {
			return email;
		}



		public void setEmail(String email) {
			this.email = email;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getDateofbirth() {
			return dateofbirth;
		}

		public void setDateofbirth(String dateofbirth) {
			this.dateofbirth = dateofbirth;
		}

		public int getAge() {
			return age;
		}

		public void setAge(int age) {
			this.age = age;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		private String address;
	
		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public static void Register(String name,String email,String password,String dateofbirth,int age,String address)
		{
			PreparedStatement stmt=null;
			try
			{
				Connection c=Mysqlclass.connection();
				String q="insert into patient (name,email,password,dateofbirth,age,address) values(?,?,?,?,?,?)";
				stmt=c.prepareStatement(q);
				stmt.setString(1,name);
				stmt.setString(2,email);
				stmt.setString(3,password);
				stmt.setString(4,dateofbirth);
				
				stmt.setInt(5,age);
				stmt.setString(6,address);
				stmt.executeUpdate();
//				return 
				
				
			}
			catch(SQLException e)
			{
				System.out.println(e.getMessage());
			}
			
		}
		public   boolean Patientlogin(String email,String Password)
		{
			PreparedStatement stmt=null;
			try
			{
				Connection c=Mysqlclass.connection();
				String q="select patientid,email,password from patient where email =?";
				stmt=c.prepareStatement(q);
				stmt.setString(1, email);
			ResultSet res=	stmt.executeQuery();
			if(res.next())
			{
			IdBase obj=new IdBase(res.getInt("patientid"));
//			System.out.println(res.getString("password"));
			if(res.getString("password").equals(Password))
			{
				String q2="select patientid from patient where email=?";
				stmt=c.prepareStatement(q2);
				stmt.setString(1,email);
				ResultSet resid=stmt.executeQuery();
				if(resid.next())
					patient_id=resid.getInt("patientid");
				return true;
			}
//			else
//				return false;
////			{
//			}
//				
			}
			
			}
			catch(SQLException e)
			{
				System.out.println(e.getMessage()+"---");
			}
			return false;
		}
		public static void viewDepartment()
		{
			try
			{
				Connection c=Mysqlclass.connection();
				String q="Select name from department";
				PreparedStatement stmt=c.prepareStatement(q);
				ResultSet res=stmt.executeQuery();
				while(res.next())
				{
					System.out.println("----->>>  "+res.getString("name")+"  <<<-----");
				}
			}
			catch(SQLException e)
			{
				System.out.println(e.getMessage());
				
			}
		}

		public static void selectDepartment(String deptname) {
			
			try
			{
				Connection c=Mysqlclass.connection();
				String q="select id from department where name=?";
				
				PreparedStatement stmt=c.prepareStatement(q);
				stmt.setString(1, deptname);
				 ResultSet res=stmt.executeQuery();
				 if(res.next())
				 {
					 dept_id=res.getInt("id");

				 }
				 else
				 {
					 System.out.println("select department from above list");
					 String deptagain=scn.nextLine();
					 selectDepartment(deptagain);
					 
					 
				 }
			}
			catch(SQLException e)
			{
				System.out.println(e.getMessage());
			}
			
		}

		public static boolean bookAppointment() {
			
			return false;
		}

		public static boolean viewSlots() {
			try
			{
				String q="select id,appointment_date,starttime,endtime from appointment where dept_id=? and is_booked=0";
				Connection c=Mysqlclass.connection();
				PreparedStatement stmt=c.prepareStatement(q);
				stmt.setInt(1,dept_id);
				ResultSet res=stmt.executeQuery();
//				
				if(res.next())
				{
					System.out.println("id"+"  "+"date"+"  "+"starttime"+" "+"endtime");
					 do {
					        System.out.println(
					        	res.getInt("id")+"   "+
					            res.getString("appointment_date") + "  " +
					            res.getString("starttime") + "   " +
					            res.getString("endtime")
					        );
					    } while (res.next());
					 return true;

					
				}
				else
				{
					System.out.println("slots are not available");
					System.out.println("select the correct department:");

					return false;
				}
			}
			catch(SQLException e)
			{
				System.out.println(e.getMessage());
			}
				return false;
			
		}

		public static boolean selectSlots(int slotid) {
			// TODO Auto-generated method stub
			try
			{
				Connection c=Mysqlclass.connection();
				String q="update appointment set is_booked=?  , patient_id=? where id=?";
				PreparedStatement stmt=c.prepareStatement(q);
				stmt.setBoolean(1,true);
				System.out.println(patient_id);
				stmt.setInt(2, patient_id);
				stmt.setInt(3, slotid);
				int res=stmt.executeUpdate();
				if(res==1)
					return true;
				else
					return false;
			
			}
			catch(SQLException e)
			{
				System.out.println(e.getMessage());
			}
			return false;
			
		}
}
