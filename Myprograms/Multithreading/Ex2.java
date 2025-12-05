
class myException extends RuntimeException {
    public myException(String message) {
        super(message);
    }
}
public class Ex2 {

public static void checkage(int age )throws myException{
    if(age<18){
        throw new myException("Age is not valid to vote");
    }
    else{
        System.out.println("You are eligible to vote");
    }
}

  public static void main(String[] args) {

    try {
      checkage(15);
    } catch (myException e) {
      System.out.println(e.getMessage());

    }

  }

}