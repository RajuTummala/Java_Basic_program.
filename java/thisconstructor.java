public class thisconstructor {
    int x,y;
    thisconstructor(){
        this(20,30); // this statement calls the parameterized constructor 
    }
    thisconstructor(int x,int y){
        this.x=x;
        this.y=y;
    }
    public static void main(String[] args) {
        thisconstructor onj1=new thisconstructor();
        System.out.println(onj1.x+" "+onj1.y);
    }
}
