class MethodOverriding {
    void show() {
        System.out.println("Parent class");
    }
}

class B extends MethodOverriding {
    void show() {
        System.out.println("Child class");
    }

    public static void main(String[] args) {
        MethodOverriding obj = new B();
        obj.show();
    }
}