
class First extends Thread{
  A obj1;
  B obj2;
    First(A obj1,B obj2){
        this.obj1= obj1;
        this.obj2=obj2;
    }
    public void run(){
      obj1.m1(obj2);
    }
}
class Second extends Thread{
A obj1;
  B obj2; 
 Second (A obj1,B obj2){
    this.obj1 = obj1;
    this.obj2 = obj2;
 }
 public void run(){
 obj2.p1(obj1);
 }
}

class A{
     synchronized void m1(B obj){
        System.out.println("method m1 running");
        obj.p2();
    }
    synchronized void m2(){
        System.out.println("method m2 running");
    }
}
class B{
    synchronized  void p1( A obj){
        System.out.println("method p1 running");
        obj.m2();
    }
    synchronized void p2(){
        System.out.println("method m2 running");
    }

}

public class Test{
   public static void main(String[] args) {
    A obj1 = new A();
    B obj2 = new B();

    First t1 = new First(obj1,obj2);
    Second t2 = new Second(obj1,obj2);

    t1.start();
    t2.start();
   }
    
}