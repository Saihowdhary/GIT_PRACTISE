public class Tree{
    //constructor
   public Tree(int left, int right){
        this.left = left;
        this.right = right;   
    }
}



public class HelloWorld {
    public static void main(String[] args) {
        Tree tree = new Tree(5, 10);
        System.out.println("Left: " + tree.left + ", Right: " + tree.right);
    }
}