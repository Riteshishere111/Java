class A extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("from thread A: i=" + i);  
        //     if(i==3){
        //         try{
        //             sleep(7000);
        //     } catch(Exception e){
        //         System.out.println("Exception handeled");
        //     }
        // }
    }
    System.out.println("Exit from A");
}
}

class B extends Thread {
    public void run() {
        for (int j = 1; j <= 5; j++) {
            System.out.println("from thread B: j=" + j);
        //     if(j==3){
        //       try{
        //           sleep(700);
        //     } catch(Exception e){
        //       System.out.println("Exception handeled");
        //     }
      
        // }
        System.out.println("Exit from B");
    }
}
}

class C extends Thread {
    public void run() {
        for (int k = 1; k <= 5; k++) {
            System.out.println("from thread C: k=" + k);
            //  if(k==3){
            //   try{
            //       sleep(700);
            // } catch(Exception e){
            //   System.out.println("Exception handeled");
            // }
        }
        System.out.println("Exit from C");
        }
    }
// }

public class threadByExtendingMethod {
    public void main(String[] args) {
        A p = new A();
        B q = new B();
        C r = new C();
        p.setPriority(10);
        q.setPriority(7);
        r.setPriority(10);
        p.setName("Ritesh");
        p.start();
        q.start();
        r.start();
    }
}