class Customer {
    int bal;

    Customer(int bal) {
        this.bal = bal;
    }

    synchronized void withdraw(int wamt) {
        System.out.println("Trying to withdraw: " + wamt);

        if (wamt > bal) {
            System.out.println("Insufficient balance, waiting for deposit...");
            try {
                wait(); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }

        bal -= wamt;
        System.out.println("Withdrawal successful. Remaining balance: " + bal);
    }

    synchronized void deposit(int damt) {
        System.out.println("Depositing amount: " + damt);
        bal += damt;
        System.out.println("Deposit completed. New balance: " + bal);
        notify();  
    }
}

public class Ex3 {
    public static void main(String[] args) {

        int balance = 10000;
        int wamt = 15000;
        int damt = 35000;

        Customer c1 = new Customer(balance);

        Thread th = new Thread() {
            @Override
            public void run() {
                c1.withdraw(wamt);
            }
        };
        th.start();
        if(wamt > balance) {
           Thread th2 = new Thread() {
            @Override
            public void run() {
                c1.deposit(damt);
            
            }
        };
        th2.start();
        }
      
    }
}
