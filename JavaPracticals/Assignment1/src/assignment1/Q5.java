/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;
import java.util.*;

public class Q5 {

    static Map<Integer, String> name = new HashMap<>();
    static Map<Integer, List<Integer>> child = new HashMap<>();

    static void printTree(int id, int level) {
        for (int i = 0; i < level; i++)
            System.out.print("  ");
        System.out.println(name.get(id));

        if (child.containsKey(id)) {
            for (int c : child.get(id)) {
                printTree(c, level + 1);
            }
        }
    }

    public static void main(String[] args) {

        name.put(1, "Clothing");
        name.put(2, "Male Clothing");
        name.put(3, "Female Clothing");
        name.put(4, "Shirts");

        child.put(1, Arrays.asList(2, 3));
        child.put(2, Arrays.asList(4));

        printTree(1, 0);
    }
}
