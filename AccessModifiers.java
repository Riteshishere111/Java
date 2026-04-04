class Base {
    public int a = 10;
    protected int b = 20;
    private int c = 30;

    void show() {
        System.out.println("Private c: " + c);
    }
}

class AccessModifierExample extends Base {
    void display() {
        System.out.println("Public a: " + a);
        System.out.println("Protected b: " + b);

        // System.out.println(c); ❌ Not accessible
    }

    public static void main(String[] args) {
        AccessModifierExample obj = new AccessModifierExample();
        obj.display();
        obj.show();
    }
}