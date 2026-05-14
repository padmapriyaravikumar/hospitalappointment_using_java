package Patient;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class Initial {

	public static void main(String[] args) throws InterruptedException {
		try
		{
			Scanner scn=new Scanner(System.in);
			System.out.println("Welcome to Hospital Appointment");
			System.out.println("Select your Role patient or doctor?");
			String role=scn.next();
			while(!role.equals("patient") && !role.equals("doctor"))
			{
				System.out.println("Enter a patient or doctor");
				String s=scn.next();
				role=s;
			}
			if(role.equals("patient"))
			{
				System.out.println("If you are newuser? Enter 'Signup'");
				System.out.println("Already have an Account? Enter 'Login'");
				String mode=scn.next();
				while(!mode.equals("login")&&!mode.equals("signup"))
				{
					System.out.println("enter login or signup");
					String s=scn.nextLine();
					mode=s;
				}
				if(mode.equalsIgnoreCase("signup"))
				{
					System.out.println("Enter you details....");
					System.out.println("Enter your Name:");
					String name=scn.next();
					System.out.println("Enter your Email:");
					String email=scn.next();
					System.out.println("Enter your Password:");
					String password=scn.next();
					System.out.println("Enter your Date_OF_birth:");
					String dateofbirth=scn.next();
					System.out.println("Enter your age:");
					int age=scn.nextInt();
					System.out.println("Enter your address:");
					String address=scn.nextLine();
					PatientDetails.Register(name, email, password, dateofbirth, age, address);
		
				}
				else if(mode.equalsIgnoreCase("login"))
				{
					System.out.println("Enter your email:");
					String email=scn.next();
					System.out.println("Enter your password:");
					String password=scn.next();
					PatientDetails patobj=new PatientDetails();
					boolean valid=patobj.Patientlogin(email, password);
					if(valid)
					{
						System.out.println("Login Successfully");
						System.out.println("Select department for appointment");
						boolean validslots=false;
						while(!validslots)
						{
							
							PatientDetails.viewDepartment();
							TimeUnit.SECONDS.sleep(1);
							String selectdept=scn.nextLine();
							PatientDetails.selectDepartment(selectdept);
							TimeUnit.SECONDS.sleep(1);
							System.out.println("view the slots");
							validslots=PatientDetails.viewSlots();
						}
						System.out.println("--select the slots--");
						System.out.println("enter id for choosing slots");
						int slotid=scn.nextInt();
						boolean check=PatientDetails.selectSlots(slotid);
						if(check)
						{
							System.out.println("Bookes a slot successfully");
							System.out.println("Thanks for using this website");
						}
						else
						{
							System.out.println("try again later");
						}


					}
					else
					{
						throw new CustomException("username or password invalid");
					}
				}
				else
					throw new CustomException("Invalid parameters");

			}
			else if(role.equalsIgnoreCase("doctor"))
			{
				System.out.println("If you are newuser? Enter 'Signup'");
				System.out.println("Already have an Account? Enter 'Login'");
				String mode=scn.next();
				if(mode.equalsIgnoreCase("signup"))
				{
				
				
				
				System.out.println("Enter your details.....");
				System.out.println("Enter your name:");
				String doctorname=scn.next();
				
				System.out.println("Enter your email:");
				String email=scn.next();
				System.out.println("Enter your password");

				String password=scn.next();
				System.out.println("Enter your department");
				String dept_name=scn.next();
				boolean val=Doctor.registerAsDoctor(doctorname, email, password, dept_name);
				if(val)
				 System.out.println("Registered succesfully");
					
				}
				else if(mode.equalsIgnoreCase("login"))
				{
					System.out.println("Enter your email:");
					String email=scn.next();
					System.out.println("Enter your password:");
					String password=scn.next();
				boolean valid=	Doctor.Doctorlogin(email, password);

					if(valid)
					{

						while(true)
						{
							System.out.println("Type 'exit' for logout |  type 1 for view appointment | type 2 for create slots ");
							String modefordoctor=scn.nextLine();
							if( modefordoctor.equals("exit"))
							{
								System.out.println("logout successfully");
								return ;
							}
							if( modefordoctor.equals("1"))
							{
								Doctor.viewappoinment();
								
							}
							else if( modefordoctor.equals("2"))
							{
								
							
							System.out.println("Create a availability slots:");
							scn.nextLine();
							System.out.println("Enter available date: eg(2026-01-26)");
							String app_date=scn.nextLine();
							System.out.println("Enter a start time: eq(10:00 am)");
							String st_time=scn.nextLine();
							System.out.println("Enter a end time: eg(10:00 pm)");
							String end_time=scn.nextLine();
							boolean flag=Doctor.createAvailability(app_date,st_time,end_time);
							if(flag)
							{
								
								System.out.println("Created Sucessfully");
							}
							else
							{
								System.out.println("try again later");
								
							}
							}
							
						}
						
					}
				
				}
			}

			
		}
		catch(CustomException e)
		{
			System.out.println(e.getMessage());
		}

	}

}
