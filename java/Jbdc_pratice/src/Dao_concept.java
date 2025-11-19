import java.sql.*;

public class Dao_concept {
    public static void main(String[] args) throws Exception {

        StudentDao dao=new StudentDao();


        Student obj2=new Student();
        obj2.rollno=5;
        obj2.name="om";

        dao.connect();

        Student obj= dao.getStudent(2);
        System.out.println(obj.name);

        dao.addStudent(obj2);
    }
}

class StudentDao{
    //Dao =design access model
    Connection con=null;
    public void connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_pratice","root","root");
    }
    public Student getStudent(int rollno) throws Exception {
        Student s=new Student();

        String query="select * from pratice where rollno="+rollno;


        Statement st=con.createStatement();
        ResultSet rs= st.executeQuery(query);

        rs.next();
        String name=rs.getString(2);

        s.name= name;;

        return s;
    }

    public void addStudent(Student s) throws Exception {
        String query= "Insert into pratice values (? , ?)";
        PreparedStatement pre = con.prepareStatement(query);

        pre.setInt(1,s.rollno);
        pre.setString(2,s.name);
        pre.executeUpdate();
    }
}

class Student {
    int rollno;
    String name;
}
