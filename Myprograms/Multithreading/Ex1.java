

class Mythread extends Thread{

public void run(){
    for(int i=1;i<=5;i++){
        System.out.println(  i+""+Thread.currentThread().getName());
try{
    Thread.sleep(2000);
}
catch(InterruptedException e){
    System.out.println(e);

    }
}
}
 public static void main(String args[]){
    Mythread t1= new Mythread();
    t1.start();

      Mythread t2= new Mythread();
    t1.start();

    t1.start();
    t2.start();



 }
}