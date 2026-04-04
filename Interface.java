interface A {
    void display();
}

class InterfaceExample implements A {
    public void display() {
        System.out.println("Interface Method");
    }

    public static void main(String[] args) {
        InterfaceExample obj = new InterfaceExample();
        obj.display();
    }
}