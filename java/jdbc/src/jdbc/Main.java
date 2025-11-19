package jdbc;


import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/jdbc_pratice";
        String uname="root";
        String password="root";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver creted");

            Connection c=DriverManager.getConnection(url,uname,password);
            System.out.println("Connection created ");

            Statement st=c.createStatement();

            ResultSet rs=st.executeQuery("select * from pratice");

            while (rs.next()){

                System.out.println("roll no "+rs.getString(1));
            }

            st.close();

//            PreparedStatement psmt=c.prepareStatement("Insert into pratice values(?,?)");
//            psmt.setInt(1,4);
//            psmt.setString(2,"vighesh");
//            psmt.execute();

            c.close();

        }catch (Exception e){
            System.out.println("Driver not found");
        }


    }
}
