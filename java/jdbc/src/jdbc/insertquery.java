package jdbc;
import java.sql.*;
import java.util.*;


public class insertquery {

	public static void main(String args[]){

		try {
		Scanner sc = new Scanner(System.in);
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_pratice","root","root");
		
		String query = "Insert into pratice(rollno,name) values(? ,?)";
		
		PreparedStatement  pr = con.prepareStatement(query);
		System.out.println("enter roll no :");
		int rollno = sc.nextInt();
		
		System.out.println("enter name :");
		String name = sc.next();
		
		pr.setInt(1, rollno);
		pr.setString(2, name);
		pr.execute();
		
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("select * from pratice");
		 while (rs.next()){

             System.out.println(rs.getInt(1)+" "+rs.getString(2));
         }

         st.close();
		con.close();
	
	}catch(Exception e) {
		System.out.println("data not inserted into table ");
		
		System.out.print("roll no is the primary key duplicate value error !!!!");
	}
	}
	
	
}
