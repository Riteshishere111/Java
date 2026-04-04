public class SuperKeyword {
    int x = 10;    
    public static void main(String[] args){
    Child obj = new Child();
        obj.display();
    }
}

class Child extends SuperKeyword{
    int x = 20;
    void display(){
        System.out.println("Child x:" + x);
        System.out.println("Parent x:" + super.x);
    }
    
}