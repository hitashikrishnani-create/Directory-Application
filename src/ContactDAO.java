import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactDAO {

    public static boolean insert(String name, String phone, String email, String address) {
        String sql = "INSERT INTO contacts(name, phone, email, address) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, phone);
            pstmt.setString(3, email);
            pstmt.setString(4, address);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static Contact searchContact(String name) {
        String sql = "SELECT * FROM contacts WHERE name = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Contact(
                        rs.getString("name"),
                        rs.getString("phone"),
                        rs.getString("email"),
                        rs.getString("address")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String search(String name) {
        Contact contact = searchContact(name);
        if (contact != null) {
            return "Name: " + contact.getName() + "\nPhone: " + contact.getPhone() +
                    "\nEmail: " + contact.getEmail() + "\nAddress: " + contact.getAddress();
        }
        return null;
    }

    public static List<String> getAllContacts() {
        List<String> contacts = new ArrayList<>();
        String sql = "SELECT * FROM contacts ORDER BY name ASC";
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String contact = "Name: " + rs.getString("name") +
                        "\nPhone: " + rs.getString("phone") +
                        "\nEmail: " + rs.getString("email") +
                        "\nAddress: " + rs.getString("address") + "\n";
                contacts.add(contact);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contacts;
    }

    public static boolean update(String name, String newPhone, String newEmail, String newAddress) {
        String sql = "UPDATE contacts SET phone = ?, email = ?, address = ? WHERE name = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newPhone);
            pstmt.setString(2, newEmail);
            pstmt.setString(3, newAddress);
            pstmt.setString(4, name);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean delete(String name) {
        String sql = "DELETE FROM contacts WHERE name = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
