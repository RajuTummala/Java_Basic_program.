class final_method1 {
    public void Dogs(){
        System.out.println("Dogs are playing games");
    }
    final void breed(){
        System.out.println("A Dog are breeding to x dog");
    }}
   class User_method extends final_method1{
        public void display(){
            super.Dogs();
            System.out.println("what do you want");
        }
        
        
        
        
    }
    public class final_method {
    
    public static void main(String[] args) {
        User_method obj1=new User_method();

    }
    }
