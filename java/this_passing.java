public class this_passing {
      int x;
       void setX(int x) {
        this.x = x; // 'this.x' refers to the object's field
    }
    public static void main(String[] args) {
        this_passing obj1 = new this_passing();
        obj1.setX(10);
        System.out.println(obj1.x);
}
}
