package Patient;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Mysqlclass {
	public static String dbname="root";
	public static String dbpwd="Selvi#23";
	public static String url="jdbc:mysql://localhost:3306/hospital";
	public static Connection connection () 
	{
		Connection c=null;
		PreparedStatement p=null;
		try
		{

			c=DriverManager.getConnection(url,dbname,dbpwd);
			
		}
		catch(SQLException e)
		{
			System.out.println(e.getMessage());
		}
		return c;
	}

}
