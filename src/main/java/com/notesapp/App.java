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
        try (Connection conn = dbconnection.getConnection()) {
            boolean running = true;
            while (running) {
                printMenu();
                running = processInput(sc, notes, conn);
            }
        } catch (SQLException e) {
            System.err.println("Unable to access Database" + e.getMessage());
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("=================((NOTES APP))===================");
        System.out.println("1. ADD NOTE");
        System.out.println("2. VIEW ALL NOTES");
        System.out.println("3. DELETE A NOTE");
        System.out.println("4. MARK AS COMPLETED");
        System.out.println("5. EXIT\n");
    }

    private static boolean processInput(Scanner sc, notesDAO notes, Connection conn) {
        System.out.println("Enter Your Selection : ");
        int selection = sc.nextInt();
        sc.nextLine();

        if (selection == 1) {
            addNote(sc, notes, conn);
        } else if (selection == 2) {
            notes.getAllNotes(conn);
        } else if (selection == 5) {
            System.out.println("Exiting.....GoodBye!!");
            return false;
        } else {
            processOtherInput(selection, sc, notes, conn);
        }
        return true;
    }

    private static void processOtherInput(int selection, Scanner sc, notesDAO notes, Connection conn) {
        if (selection == 3) {
            deleteNote(sc, notes, conn);
        } else if (selection == 4) {
            markComplete(sc, notes, conn);
        } else {
            System.out.println("Enter an valid input!");
        }
    }

    private static void addNote(Scanner sc, notesDAO notes, Connection conn) {
        System.out.println("Enter Your Note: ");
        String note = sc.nextLine();
        System.out.println("Enter Your Content: ");
        String content = sc.nextLine();
        notes.addNotes(note, content, conn);
    }

    private static void deleteNote(Scanner sc, notesDAO notes, Connection conn) {
        System.out.println("Enter the id to delete: ");
        int id = sc.nextInt();
        sc.nextLine();
        notes.deleteNotes(id, conn);
    }

    private static void markComplete(Scanner sc, notesDAO notes, Connection conn) {
        System.out.println("Enter the id to Mark as Complete: ");
        int id = sc.nextInt();
        sc.nextLine();
        notes.markComplete(id, conn);
    }
}
