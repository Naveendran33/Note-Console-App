package com.notesapp.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class notesDAO {
    public void getAllNotes(Connection conn) {
        String sql = "SELECT *" + "FROM notes";
        try (PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();) {
            boolean found = false;

            while (rs.next()) {
                if (!found) {
                    System.out.println("ALL Notes:");
                    found = true;
                }
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String content = rs.getString("content");
                boolean completed = rs.getBoolean("completed");
                System.out.print("ID: " + id + " ||Task: " + title + " ||Content: " +
                        content);
                if (completed) {
                    System.out.print("   ||(Completed)");
                }
                System.out.println();
            }
            if (!found) {
                System.out.println("No Notes Found!");
            }
            System.out.println(
                    "------------------------------------------------------------------------------------------------------");

        } catch (Exception e) {
            System.err.println("Connection Establish Failed!! " + e.getMessage());
        }
    }

    public void addNotes(String title, String content, Connection conn) {
        String sql = "INSERT INTO notes (title,content) VALUES (?,?)";
        try (
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, title);
            stmt.setString(2, content);
            stmt.execute();
            System.out.println("Note Added Successfully!!");
        } catch (Exception e) {
            System.err.println("Failed to Add the Note " + e.getMessage());
        }
    }

    public void deleteNotes(int id, Connection conn) {
        if (check(id, conn)) {
            String sql = "DELETE FROM notes WHERE id = ?";
            try (
                    PreparedStatement prips = conn.prepareStatement(sql);) {
                prips.setInt(1, id);
                prips.executeUpdate();
                System.out.println("Deleted the note succesfully!");
            } catch (Exception e) {
                System.err.println("Cannot Able to Delete the notes " + e.getMessage());
            }
        } else {
            System.out.println("No Notes Found at Note ID.." + id);
        }

    }

    public void markComplete(int id, Connection conn) {
        if (check(id, conn)) {
            String sql = "UPDATE notes SET completed = true WHERE id = ?";
            try (
                    PreparedStatement prips = conn.prepareStatement(sql)) {
                prips.setInt(1, id);
                prips.executeUpdate();
                System.out.println("Marked as Completed");
            } catch (Exception e) {
                System.err.println("Unable to Mark as Complete Some Error Accured" + e.getMessage());
            }
        } else {
            System.out.println("No Notes Found at ID.." + id);
        }

    }

    public boolean check(int id, Connection conn) {
        String sql = "SELECT 1 FROM notes WHERE id = ?";
        try (PreparedStatement prips = conn.prepareStatement(sql);) {
            prips.setInt(1, id);
            ResultSet rs = prips.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.err.println("Connection Failed!!");
        }
        return false;
    }

}