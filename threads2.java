
    class hi implements Runnable{
    public void run(){
       for(int i=0;i<5;i++){
		   System.out.println(Thread.currentThread().getName()+" "+i);
	   }
    }
    }
    
    
public class threads2 {    
public static void main(String args[])
{
		hi t= new hi();
		Thread b=new Thread(t,"hi-[1]");
		Thread c=new Thread(t,"hi-[2]");
		b.start();
		c.start();
		
		try{
			b.join(0);
		}
		catch(InterruptedException e){
			System.out.println(e);
		}
		System.out.println(b.currentThread().getName());
		System.out.println(c.currentThread().getName());

}
}


