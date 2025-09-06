class vechicle {
void run(){
    System.out.println("Vechice is running");
}
    
}
class Bike2 extends vechicle {

    void run(){
        System.out.println("Bike is running safely");
    }
    public static void main(String[] args) {
        Bike2 obj1=new Bike2();
        obj1.run();
    }
}