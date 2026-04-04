interface A {
    void show();
}

interface B {
    void display();
}

class Test implements A, B {
    public void show() {
        System.out.println("Interface A");
    }

    public void display() {
        System.out.println("Interface B");
    }

    public static void main(String[] args) {
        Test obj = new Test();
        obj.show();
        obj.display();
    }
}