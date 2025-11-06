/*
Represents a square shape with a side length

@author Aidan Cissell
@version 1.0
*/

public class Square {
    private double side;

    /*
    Construct a new Square with 0.0
    */
    public Square() {
        this.side = 0.0;
    }

    /*
    Construct a new Square with specified side length
    @param s the length of the square's side 
    */
    public Square(double s) {
        this.side = s;
    }
    /*
    get the side length of the square
    @return the side length
    */
    public double getSide() {
        return side;
    }
    /* 
    Sets the side length of the square
    @param side the new side length
    */
    public void setSide(double side) {
        this.side = side;
    }
    /*
    Calculates and returns the area of the square
    @return the area of the square
    */
    public double getArea() {
        return side * side;
    }
    /*
    returns a string representation of the square
    @returns a string in the format "Square [side=x.x, area = x.x]"
    */
    @Override
    public String toString() {
        return "Square [side=" + side + ", area=" + getArea() + "]";
    
    }

}