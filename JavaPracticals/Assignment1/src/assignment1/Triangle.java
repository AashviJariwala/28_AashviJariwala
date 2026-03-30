/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package assignment1;


public class Triangle implements Shape{
    
    public double base;
    public double height ;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    
    
    @Override
    public double getArea() {
       return 1/2*base*height;
    }

    @Override
    public String toString() {
        return "Triangle{" + "base=" + base + ", height=" + height + '}';
    }
    
    
    
}
