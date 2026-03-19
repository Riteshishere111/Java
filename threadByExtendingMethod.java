class A extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("from thread A: i=" + i);
        }
        System.out.println("Exit from A");
    }
}

class B extends Thread {
    public void run() {
        for (int j = 1; j <= 5; j++) {
            System.out.println("from thread B: j=" + j);
        }
        System.out.println("Exit from B");
    }
}

class C extends Thread {
    public void run() {
        for (int k = 1; k <= 5; k++) {
            System.out.println("from thread C: k=" + k);
        }
        System.out.println("Exit from C");
    }
}

public class threadByExtendingMethod {
    public void main(String[] args) {
        A p = new A();
        B q = new B();
        C r = new C();

        p.start();
        q.start();
        r.start();
    }
}