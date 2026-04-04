public class FinalKeyword {
    final int x =10;

    void display(){
        System.out.println("Value of x: " +x);
    }
    public static void main(String[] args){
        FinalKeyword obj = new FinalKeyword();
        obj.display();
    }
}

