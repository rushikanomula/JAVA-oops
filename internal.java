import java.util.*;
class messageboard{
    private List<message> board = new ArrayList<>();
    public synchronized void send(String from, String to,String content){
        board.add(new message(content,from,to));
        System.out.println(from+"  --> "+to+"  "+content);
        notifyAll();
    }
    public synchronized message recive(String to) throws InterruptedException{
        while(true){
            Iterator<message> itr = board.iterator();
            while(itr.hasNext()){
                message x =itr.next();
                if(x.to.equals(to)){
                    itr.remove();
                    System.out.println(x.to+" received from "+x.from+":  "+x.content);
                    return x;
                }
            }
            wait();

            }
        }
    }

class message{
    String content;
    String from;
    String to;
    message(String content,String from,String to){
        this.content=content;
        this.from=from;
        this.to=to;
    }

}
class chatuser extends Thread{
    messageboard mb;
    String content;
    String from;
    String to;
    boolean sendFirst;
    chatuser(messageboard mb,String content,String from,String to,boolean  sendFirst){

   
        this.mb=mb;
        this.content=content;
        this.from=from;
        this.to=to;
        this.sendFirst=sendFirst;
    }




    public void run() {
        System.out.println(from+"  entered the chat room");
         try {
            if (sendFirst) {
                mb.send(from, to, content);
                mb.recive(from);
            } else {
                mb.recive(from);
                mb.send(from, to, content);
            }
        } catch (InterruptedException e) {
            System.out.println(from + " was interrupted");
        }
        System.out.println(from + " left the chat room");
    }




}

class internal{
     public static void main(String[]s){
        messageboard mb = new messageboard();
        chatuser alice = new chatuser(mb,"Hello Bob!","Alice","Bob",true);
        
        alice.start(); 
        chatuser bob = new chatuser(mb,"How are you Charlie?","Bob","Charlie",false);
        
        bob.start();
        chatuser charlie = new chatuser(mb,"I am doing great!","Charlie","Alice",false);
        
        charlie.start();
        try {
            alice.join();
            bob.join();
            charlie.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }   


    }

}

