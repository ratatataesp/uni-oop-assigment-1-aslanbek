package models;

import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> v = new ArrayList<>();
    // addPoint(Point) - adds to the container
    public void addPoint(Point p){
        v.add(p);
    }
    // calculatePerimeter()
    public double calculatePerimeter() {
        if (v.size() < 3) return 0;
        double perimeter = 0;
        for (int i = 0; i < v.size(); i++) {
            perimeter += v.get(i).distance(v.get((i + 1) % v.size()));
        }
        return perimeter;
    }
    // getAverageSide()
    public double getAverageSide(){
        if (v.size() < 3)return 0;
        return calculatePerimeter() / v.size();
    }
    


    // getLongestSide()
    public double getLongestSide(){
        if(v.isEmpty())return 0;
        double longest = 0;
        for(int i = 0;i< v.size(); i++){
            if(v.get(i).distance(v.get((i + 1) % v.size()))>longest){
                longest = v.get(i).distance(v.get((i + 1) % v.size()));
            }
        }
        return longest;
    }
}
