    class King implements Runnable{
        String to ;
        King(String x){
            

        to =x;

        }
    @Override
    public void run() {
            m1();

            
        
    }
    void m1()
    {
        System.out.println(Thread.currentThread().getName()+to);
            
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






public class tt {
    public static void main(String[] args) {
        King k = new King("@gmail");
        Queen q = new Queen();
      Thread t = new Thread(k,"zoya");
      Thread t1 = new Thread(k,"koya");
        t.start();
        t1.start();
        System.out.println("Exiting Main");
      
    }
}
