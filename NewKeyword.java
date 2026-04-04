class NewKeyword {
    int x = 5;
    
    void display(){
        System.out.println("value of x: " + x);
    }
    public static void main(String[] args){
        NewKeyword obj = new NewKeyword(); //OBJECT created using 'new'
        obj.display();
    }
}
