package com.notesapp;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import com.notesapp.DAO.notesDAO;
import com.notesapp.config.dbconnection;

public final class App {
    public static void main(String[] args) {
        final notesDAO notes = new notesDAO();
        Scanner sc = new Scanner(System.in);
        int selection;
        try (Connection conn = dbconnection.getConnection()) {
            do {
                System.out.println("=================((NOTES APP))===================");
                System.out.println("1. ADD NOTE");
                System.out.println("2. VIEW ALL NOTES");
                System.out.println("3. DELETE A NOTE");
                System.out.println("4. MARK AS COMPLETED");
                System.out.println("5. EXIT\n");
                System.out.println("Enter Your Selection : ");
                selection = sc.nextInt();
                sc.nextLine();
                int id;

                switch (selection) {
                    case 1:
                        System.out.println("Enter Your Note: ");
                        String note = sc.nextLine();
                        System.out.println("Enter Your Content: ");
                        String content = sc.nextLine();
                        notes.addNotes(note, content, conn);
                        break;
                    case 2:
                        notes.getAllNotes(conn);
                        break;
                    case 3:
                        System.out.println("Enter the id to delete: ");
                        id = sc.nextInt();
                        sc.nextLine();
                        notes.deleteNotes(id, conn);
                        break;
                    case 4:
                        System.out.println("Enter the id to Mark as Complete: ");
                        id = sc.nextInt();
                        sc.nextLine();
                        notes.markComplete(id, conn);
                        break;
                    case 5:
                        System.out.println("Exiting.....GoodBye!!");
                        break;
                    default:
                        System.out.println("Enter an valid input!");
                }

            } while (selection != 5);
        } catch (SQLException e) {
            System.err.println("Unable to access Database" + e.getMessage());
        }

        sc.close();
    }
}
