
class Animal{  
void eat(){System.out.println("eating...");}  
}  
class Dog extends Animal{  
void bark(){System.out.println("barking...");}  
}  
class Cat extends Animal{  
void meow(){System.out.println("meowing...");}  
}  
class TestInheritance3{  
public static void main(String args[]){  
Cat c=new Cat();  
Dog g = new Dog();
String S1= "Dog";
String s2 = "Cat";
System.out.printf("");
c.meow();  
c.eat(); 
//c.bark();//C.T.Error  
}}  
