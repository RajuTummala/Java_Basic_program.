class Datatypes{
    String name;
    int age;
    public void display(String s1,int s2){
        name=s1;
        age=s2;

    System.out.println(name+" "+age);
    }
    public void show(){
        System.out.println(name+" "+age);
    }
public static void main(String args[]){
    Datatypes d1 =new Datatypes();
    d1.display("raju",19);
    d1.display("srinuvas",20);
    d1.show();
    
}
}

