import java.util.ArrayList;

class banktest{
    public static void main(String[] args){
        BankAccount account = new BankAccount();
        int count = 10000;
        
       
        ArrayList<Thread> depo = new ArrayList<>();
        ArrayList<Thread> with = new ArrayList<>();

        for(int i = 0 ; i < 2 ;i++){
            Thread Depositor = new Thread(new Runnable() {
                public void run(){
                    for(int j = 0; j< count; j++){
                        account.deposit(1);
                    }
                }
            });
            
            Thread Withdraw = new Thread(new Runnable() {
                public void run(){
                    for(int j = 0; j< count; j++){
                        account.withdraw(1);
                    }
                }
            });
           
           Depositor.start();
           Withdraw.start();
        }

        for(Thread t : depo){
            try{
                t.join();
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }

        for(Thread t : with){
            try{
                t.join();
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }

        System.out.println(account.getBalance());

    }

}