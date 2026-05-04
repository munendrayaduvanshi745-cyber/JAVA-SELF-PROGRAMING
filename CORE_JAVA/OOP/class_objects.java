package OOP;

public class class_objects {
    public static void main(String[] args) {
        // Student obj  = new Student();
        // obj.studentid=123;
        // obj.studentname="munendra";
        // obj.age =22;
        // obj.displaystudentdata();

        areaofrectangle obj = new areaofrectangle();
        obj.length =22;
        obj.width = 40;
        obj.area();
        obj.perimeter();
        
    }
    
}

//  class Student  {
//     int studentid ;
//     String studentname;
//     int age;
//     void displaystudentdata(){
//         System.out.println("Id:-"+studentid +"Name:-"+studentname+"age:-"+age);
//     }

    
// }

 class areaofrectangle {
    int length;
    int width;
    int area(){
        return length *width;
    }

    int perimeter(){
        return 2*(length + width);

    }

    
}
