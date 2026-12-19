    class King implements Runnable{

    @Override
    public void run() {
            m1();
            
        
    }
    void m1()
    {
        for (int i = 1; i < 10; i++) {
            System.out.println(Thread.currentThread().getName()+" "+i);
            try{
                Thread.sleep(1000);
            }
            catch(Exception e){
                
            }
  
        }
    }
}
class Queen implements Runnable
{
    @Override
    public void run() {
        m2();
        
    }
    void m2()
    {
    for (int i = 10; i >0; i--) {
        
            System.out.println(Thread.currentThread().getName()+" "+i);
            try{
                Thread.sleep(1000);
            }
            catch(Exception e){

            }
        }
    }
}






public class thread {
    public static void main(String[] args) {
        King k = new King();
        Queen q = new Queen();
      Thread t = new Thread(k,"Veer");
      Thread t1 = new Thread(q,"Laxmi");
        t.start();
        t1.start();
        System.out.println("Exiting Main");
      
    }
}
