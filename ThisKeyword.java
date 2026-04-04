class ThisKeyword {
    int x;
    ThisKeyword(int x){
        this.x = x;// 'this.x' refers to instance variable
    }
    void display(){
        System.out.println("Value of x: " + x);
    }
    public static void main(String[] args){
        ThisKeyword obj = new ThisKeyword(10);
        obj.display();
    }
}
