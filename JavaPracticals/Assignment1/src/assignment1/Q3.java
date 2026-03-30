/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

import java.util.*;
/**
 *
 * @author root
 */


interface Featurable {
    void setForeground(String c);
    void setBackground(String c);
    void setFont(String f);
}

class TableException extends Exception {
    TableException(String msg) {
        super(msg);
    }
}

class DataTable implements Featurable {

    String[][] table;
    int rows, cols;

    DataTable(int r, int c) throws TableException {
        if (r > 200 || c > 200)
            throw new TableException("Rows/Columns > 200 not allowed");
        rows = r;
        cols = c;
        table = new String[r][c];
    }

    void insert(int r, int c, String v) {
        table[r][c] = v;
    }

    void display() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++)
                System.out.print((table[i][j] == null ? "-" : table[i][j]) + "\t");
            System.out.println();
        }
    }

    public void setForeground(String c) {}
    public void setBackground(String c) {}
    public void setFont(String f) {}
}

public class Q3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DataTable dt = null;

        while (true) {
            System.out.println("\n--- DATA TABLE MENU ---");
            System.out.println("1. Create Table");
            System.out.println("2. Insert Value");
            System.out.println("3. Display");
            System.out.println("0. Exit");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    try {
                        System.out.print("Rows: ");
                        int r = sc.nextInt();
                        System.out.print("Cols: ");
                        int c = sc.nextInt();
                        dt = new DataTable(r, c);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Row: ");
                    int r = sc.nextInt();
                    System.out.print("Col: ");
                    int c = sc.nextInt();
                    System.out.print("Value: ");
                    String v = sc.next();
                    dt.insert(r, c, v);
                    break;

                case 3:
                    dt.display();
                    break;

                case 0:
                    return;
            }
        }
    }
}


