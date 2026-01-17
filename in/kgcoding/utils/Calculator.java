package in.kgcoding.utils;

import in.kgcoding.geometry.Circle;
import in.kgcoding.geometry.Rectangle;

public class Calculator {

    public static void main(String[] args) {
         Circle cir = new Circle(5);

        Rectangle rect  = new Rectangle(3,4);

        double cirArea = Math.PI * Math.pow(cir.radius , 2);
        double rectArea = rect.breath * rect.breath;

        System.out.printf(
                "Area of the circle is : %f, Area of the rectangle is : %f",
                cirArea,
                rectArea
        );


    }
}
