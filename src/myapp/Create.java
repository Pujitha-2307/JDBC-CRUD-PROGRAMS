package myapp;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class Create{

    public static void main(String[] args) {

        try {
       
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/24wh1a0597",
                    "root",
                    "2007"   
            );

            Statement st = con.createStatement();
            String insertQuery = "INSERT INTO course VALUES ('106','dbms')";
            int rows = st.executeUpdate(insertQuery);
            if (rows > 0) {
                System.out.println("Record Inserted Successfully\n");
            }
            ResultSet rs = st.executeQuery("SELECT * FROM course");
            System.out.println("Course Table Data:");
            while (rs.next()) {
                System.out.println(
                        rs.getString("course_id") + "\t" +
                        rs.getString("course_name")
                );
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

