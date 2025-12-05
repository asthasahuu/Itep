

import java.util.Scanner;

class InsufficientException extends Exception{
    public InsufficientException(String message){
        super(message);
    }   
}

class Bank{
    int bal;
    Bank(int bal){
        this.bal=bal;
    }
}
   void withdraw()throws InsufficientException{
    Scanner sc = new Scanner (System.in);
    System.out.println("Enter withdraw amount:");
    int wamt = sc.nextInt();
    if(wamt>bal){
        throw new InsufficientException("Insufficient balance to withdraw "+wamt);
    }
    else{
        bal=bal - wamt;
        System.out.println("Withdrawal successful. Remaining balance: " + bal);
    }

   }


public class Exceptionn {
    public static void main(String[] args) {
       Scanner sc = new Scanner (System.in);
       System.out.println("Enter balance:");
       int bal = sc.nextInt();
      Bank b = new Bank(bal);
          
  try{
    b.withdraw();
  }
  catch(InsufficientException e){   
     System.out.println(e.getMessage());

      }
    }
}