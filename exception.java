

import java.io.*;
class MyTask extends Thread{
    String to; 
    String name;
    File file;
    MyTask(File file1,String emailid,String name1)
    {
        file =file1;
        to = emailid;
        name=name1;
    }
    
    

    void m2() {
         
        synchronized (this.file) {
            try {
                FileWriter writer = new FileWriter(file, true);

                for (int i = 1; i <= 5; i++) {
                    writer.write(to + "       "+ name);
                    writer.flush();
                    Thread.sleep(100);
                }

                writer.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

    public void run() {
        m2();
    }
}

public class exception {
    public static void main(String[] args) {
        File file = new File("output.txt");

        MyTask t1 = new MyTask(file,"zoya@","zoya");
        MyTask t2 = new MyTask(file,"koya@","koya");
       
        t1.start();
        t2.start();
    }
}

