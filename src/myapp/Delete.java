package myapp;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class Delete{

    public static void main(String[] args) {

        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/24wh1a0597",
                "root",
                "2007"   
            );

            Statement st = con.createStatement();

            // 3. DELETE Query
            String deleteQuery =
                "DELETE FROM course WHERE course_id='105'";

            int rows = st.executeUpdate(deleteQuery);

            if (rows > 0) {
                System.out.println("Record Deleted Successfully\n");
            } else {
                System.out.println("Record Not Found\n");
            }

            // 4. DISPLAY (SELECT)
            ResultSet rs = st.executeQuery("SELECT * FROM course");

            System.out.println("Course Table After Delete:");
            while (rs.next()) {
                    System.out.println(
                    rs.getString("course_id") + "\t" +
                    rs.getString("course_name")
                );
            }

            // 5. Close connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

