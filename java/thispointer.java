public class thispointer {
     int num1=10;
    String Name="Welcome";
    public void Instance_variable(int i,String name){
        this.num1 =i ;
        this.Name = name;
        System.out.println(this.num1+" "+this.Name);
    }
    public  void display(){
        System.out.println(num1+" "+Name);
    }
    public static void main(String[] args) {
        thispointer obj1 = new thispointer();
        obj1.display();

        
        System.out.println(obj1.num1);



    }
}


