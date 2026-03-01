package myapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

public class Update {

    public static void main(String[] args) {

        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/24wh1a0597",
                "root",
                "2007"   // change to 2007 if needed
            );

            Statement st = con.createStatement();

            // 3. UPDATE Query
            String updateQuery =
                "UPDATE course SET course_name='Data Science' WHERE course_id='C101'";

            int rows = st.executeUpdate(updateQuery);

            if (rows > 0) {
                System.out.println("Record Updated Successfully\n");
            } else {
                System.out.println("Record Not Found\n");
            }

            // 4. DISPLAY (SELECT)
            ResultSet rs = st.executeQuery("SELECT * FROM course");

            System.out.println("Course Table After Update:");
           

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
