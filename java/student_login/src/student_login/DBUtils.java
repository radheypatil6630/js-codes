package student_login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtils {

	public static Connection getConnection()throws SQLException{
		
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_pratice","root","root");
	}
}
