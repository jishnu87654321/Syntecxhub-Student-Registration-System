import java.sql.*;

public class StudentDAO {

    public void addStudent(String name, String email, String course) {
        String query = "INSERT INTO students(name, email, course) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, course);
            ps.executeUpdate();
            System.out.println("Student Registered Successfully!");

        } catch (Exception e) {
            System.out.println("Error Adding Student: " + e.getMessage());
        }
    }

    public void viewStudents() {
        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("email") + " | "
                        + rs.getString("course"));
            }

        } catch (Exception e) {
            System.out.println("Error Viewing Students: " + e.getMessage());
        }
    }

    public void updateStudent(int id, String name, String email, String course) {
        String query = "UPDATE students SET name=?, email=?, course=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, course);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Student Updated Successfully!");
            else
                System.out.println("Student Not Found!");

        } catch (Exception e) {
            System.out.println("Error Updating Student: " + e.getMessage());
        }
    }

    public void deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student Deleted!");

        } catch (Exception e) {
            System.out.println("Error Deleting Student: " + e.getMessage());
        }
    }
}
