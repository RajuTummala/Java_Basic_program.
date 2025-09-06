class MyClass {
    int x, y;   // instance variables

    // Constructor
    MyClass(int x, int y) {
        this.x = x;  // store values in instance variables
        this.y = y;
    }

    void display() {
        System.out.println("Object: " + x + " " + y);
    }
}

public class Main {

    // Method that accepts object as parameter
    static void sample(MyClass obj) {
        obj.display();  // call object's method
    }

    public static void main(String[] args) {
        MyClass obj1 = new MyClass(1, 2);

        // Call method and pass object
        sample(obj1);
    }
}
