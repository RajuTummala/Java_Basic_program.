class Student {
    String name;
    int age;
    public Student(){
        System.out.println("welcome to the constructor");
    }
    public Student(String s1,int s2 ){
       name =s1;
        age =s2;
        System.out.println(name + " "+age);

    }
    public static void main(String[] args) {
        Student obj1 = new Student();
        Student obj2 =new Student("raju",19);
        Student obj3=new Student("hello",28);
        
    }
}
