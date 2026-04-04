public class StaticKeyword {
    static int count = 0; //static variable

    StaticKeyword(){
        count++; //increments shared variable
        System.out.println("Object count: " + count);
    }
    public static void main(String[] args){
        StaticKeyword obj1 = new StaticKeyword();
        StaticKeyword obj2 = new StaticKeyword();
        StaticKeyword obj3 = new StaticKeyword();
    }
}

//                      OR

/*
class StaticKeyword{
    static void display(){
        System.out.println("Static method Called");
    }

    public static void main(String[] args){
    display(); // no objects needed
    }
}
*/