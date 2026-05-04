package CORE_JAVA;


class Students {
    int stuid =101;
    String Name = "munendra";

    void display(){
        System.out.println("student :"+ Name + "id" + stuid);
    }
    
}

public class oops {
    public static void main(String[] args) {
        Students std1 = new Students();
        std1.display();
        
    }
    
}

