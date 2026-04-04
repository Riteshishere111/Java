class SingleInheritance {
    void show() {
        System.out.println("Parent");
    }
}

class B extends SingleInheritance {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
    }
}