/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package assignment1;


public class Assignment1 {
    public static void main(String[] args) {
       Shape s1=new Rect(10,20);
        System.out.println("Area of rectangle : "+s1.getArea());
        s1=new Triangle(55.02,45.5);
        System.out.println("Area of triangle : "+s1.getArea());
    }
    
}
