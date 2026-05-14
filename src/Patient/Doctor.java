package Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Doctor {

	public static int dept_id = -1;
	public static int doctor_id = -1;
	public static int doctor_dept_id = -1;

	public static boolean registerAsDoctor(String name, String email, String password, String depart) {
		PreparedStatement stmt = null;
		int ans = -1;
		try {
			Connection c = Mysqlclass.connection();
			String q = ("select id from department where name=?");

			stmt = c.prepareStatement(q);
			stmt.setString(1, depart);
			ResultSet res = stmt.executeQuery();
			if (res.next()) {
				dept_id = res.getInt("id");
			} else {
				String q2 = "insert into department (name) values(?)";
				stmt = c.prepareStatement(q2);
				stmt.setString(1, depart);
				int res2 = stmt.executeUpdate();
				System.out.println(res2);
				String q4 = ("select id from department where name=?");

				stmt = c.prepareStatement(q4);
				stmt.setString(1, depart);
				ResultSet res3 = stmt.executeQuery();
				if (res3.next()) {
					dept_id = res3.getInt("id");
				}

			}
			String q3 = "insert into doctor( name,email,password,dept_id) values(?,?,?,?)";
			stmt = c.prepareStatement(q3);
			stmt.setString(1, name);
			stmt.setString(2, email);
			stmt.setString(3, password);
			if (dept_id != -1)
				stmt.setInt(4, dept_id);
			else
				throw new CustomException("department_id does not exist");
			ans = stmt.executeUpdate();

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} catch (CustomException e) {
			System.out.println(e.getMessage());
		}
		if (ans == 1)
			return true;

		return false;
	}

	public static boolean Doctorlogin(String email, String Password) {

		try {
			String q = "select id,email,password,dept_id from doctor where email=?";

			Connection c = Mysqlclass.connection();
			PreparedStatement stmt = c.prepareStatement(q);
			stmt.setString(1, email);
			ResultSet res = stmt.executeQuery();

			if (res.next()) {
				if (res.getString("password").equals(Password)) {
					doctor_id = res.getInt("id");
					doctor_dept_id = res.getInt("dept_id");
					System.out.println("Login successfully");
					return true;
				} else
					throw new CustomException("password invalid");

			} else {
				throw new CustomException("user does not exists");

			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} catch (CustomException e) {
			System.out.println(e.getMessage());
		}
		return false;
	}

	public static String changeTime(String changetime) {
		changetime = changetime.trim().replaceAll("\\s+", " ").toUpperCase();
		DateTimeFormatter input_format = DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH);
		DateTimeFormatter output_format = DateTimeFormatter.ofPattern("HH:mm:ss");
		LocalTime time = LocalTime.parse(changetime, input_format);
		String dbtime = time.format(output_format);
		return dbtime;

	}

	public static boolean createAvailability(String app_date, String st_time, String end_time) {

		st_time = changeTime(st_time);
		end_time = changeTime(end_time);

		try {
			Connection c = Mysqlclass.connection();
			String q = "insert into appointment (doctor_id,dept_id,appointment_date,starttime,endtime) values(?,?,?,?,?)";

			PreparedStatement stmt = c.prepareStatement(q);
			if (doctor_id != -1)
				stmt.setInt(1, doctor_id);
			if (doctor_dept_id != -1)
				stmt.setInt(2, doctor_dept_id);
			stmt.setString(3, app_date);
			stmt.setString(4, st_time);
			stmt.setString(5, end_time);
			int res = stmt.executeUpdate();
			if (res == 1)
				return true;
			else
				return false;
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

		return false;
	}

	public static void viewappoinment() {
		try {
			String q = "select patient_id,appointment_date,starttime,endtime from appointment where doctor_id=?";

			Connection c = Mysqlclass.connection();
			PreparedStatement stmt = c.prepareStatement(q);
			stmt.setInt(1, doctor_id);
			ResultSet res = stmt.executeQuery();
			while (res.next()) {
				int patient_id = res.getInt("patient_id");

				String q2 = "select name from patient where patientid=?";
				PreparedStatement st = c.prepareStatement(q2);
				st.setInt(1, patient_id);
				ResultSet resinner = st.executeQuery();

				if (resinner.next()) {
					System.out.println(resinner.getString("name") + " " + res.getString("appointment_date") + " "
							+ res.getString("starttime") + " " + res.getString("endtime"));
				}
			}

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

	}
}
