/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;

public class Rect implements Shape{

    public double l;
    public double b;

    public Rect(double l, double b) {
        this.l = l;
        this.b = b;
    }
    
    @Override
    public double getArea() {
        return l*b;
    }

    @Override
    public String toString() {
        return "Rect{" + "l=" + l + ", b=" + b + '}';
    }
    
    
    
}
