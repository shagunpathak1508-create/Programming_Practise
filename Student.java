import java.util.*;
public class Student {
    String name;
    int roll_no;
    float marks;

    Student(String name,int roll_no,int marks){
        this.name=name;
        this.roll_no=roll_no;
        this.marks=marks;
    
    }

    void displayDetails(){
        System.out.println("name: "+name);
        System.out.println("roll no.: "+roll_no);
        System.out.println("marks: "+marks);

    }

    void calculateGrade(){
        if(marks>=90){
            System.out.println("grade: A");
        }
        else if(marks>80 && marks<90){
            System.out.println("grade: B");
        }
        else if(marks>70 && marks<80){
            System.out.println("grade: C");
        }
        else if(marks>60 && marks<70){
            System.out.println("grade: C");
        }
        else{
            System.out.println("grade: F");
        }
        

    }



    

    public static void main(String args[]){
        Student s1=new Student("shagun",117,94);
        Student s2=new Student("aryan",119,89);
        s1.displayDetails();
        s1.calculateGrade();

        System.out.println(" ");
        s2.displayDetails();
        s2.calculateGrade();
    }



}
