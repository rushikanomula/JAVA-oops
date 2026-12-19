import java.lang.management.*;
class Task extends Thread
{
    Object first,second;
    Task(String name, Object first, Object second)
    {
        super(name);
        this.first = first;
        this.second = second;
        setDaemon(true);
    }
    public void run(){
        synchronized(first){
            System.out.println(Thread.currentThread().getName()+" locked "+first);

            synchronized(second){
            System.out.println(Thread.currentThread().getName()+" locked "+second);
            
        }
    }
}
}
public class deadlock{
    public static void main(String[]s) throws InterruptedException{
        Object A = new Object();
        Object B = new Object();
        new Task("t1",A,B).start();
        new Task("t2",B,A).start();

        ThreadMXBean tnb = ManagementFactory.getThreadMXBean();
        long[] ids = tnb.findDeadlockedThreads();
        if(ids != null){
            for(ThreadInfo info : tnb.getThreadInfo(ids)){
                System.out.println(info.getThreadName() + " is deadlocked." + info.getLockOwnerName());
            }
        }
        else {
    System.out.println("No deadlock detected");
}

    }
}
