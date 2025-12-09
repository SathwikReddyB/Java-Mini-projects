package AccountManagement;

public class BankManagement {

    class Bank{
        private double accNum = 2345;
        private String accHolder;
        private double balance;
         private static int accountsCount = 0;

        Bank(int id, String accHolder, double balance){
            this.accNum = accNum++;
            this.accHolder = accHolder;
            this.balance = balance;
            Bank.accountsCount++;
        }
        
        public double getBalance(){
            return this.balance;
        }

        public String getHolderName(){
            return this.accHolder;
        }
            
        public double getAccNum(){
            return this.accNum;
        }

        public void deposit(double amount){
            this.balance += amount;
            System.out.println("credited");
        }

        public void withdraw(double amount){
            if (balance < amount){
                System.out.println("insufficient");
            }
            else:


        }

        
    }

    public class BankManagementSystem{

        public static void main(String args[]){
            
        }
    }
    
    
}
