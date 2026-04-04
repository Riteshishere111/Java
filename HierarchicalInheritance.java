class HierarchicalInheritance {
    void show() { System.out.println("Parent"); }
}

class B extends HierarchicalInheritance {}
class C extends HierarchicalInheritance {}

class Test {
    public static void main(String[] args) {
        B obj1 = new B();
        C obj2 = new C();
        obj1.show();
        obj2.show();
    }
}