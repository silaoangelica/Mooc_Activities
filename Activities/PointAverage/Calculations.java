package PointAverage;

import java.util.ArrayList;

public class Calculations {

    private ArrayList<Integer> grades;

    //constructor
    public Calculations(){
        this.grades = new ArrayList<>();
    }

    //add a grade on the array
    public void addGrade(int newGrade){
        if(newGrade >= 0 && newGrade <= 100){
            grades.add(newGrade);
        }
    }

    //compute the average of the grade on the array
    public double getAverage(){

        if(grades.isEmpty()){
            return -1;
        }

        //assume sum is 0;
        int sum = 0;

        for(int grade : grades){
            sum = sum + grade;
        }
        return (sum * 1.0)/ grades.size();
    }
    
}
