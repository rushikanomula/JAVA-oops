import java.util.ArrayList;
class watcher{
    String name;
    String subscription;
    String status;
    int price;
    ArrayList<movie> watchlist1 = new ArrayList<>();
    ArrayList<webseries> watchlist2 = new ArrayList<>();
    ArrayList<movie> his1;
    ArrayList<webseries> his2;
    String watchstatus;


     void add(movie item) {
        watchlist1.add(item);
    }

    void remove(movie item) {
        watchlist1.remove(item);
    }

    void info(){
        for(Object i: watchlist1){
            System.out.println(watchlist1.indexOf(i));
        }
    }
    
    void startM(movie m)
        {
            System.out.println("Movie started: " + m.name);
            his1 = new ArrayList<>();
            his1.add(m);
            watchstatus = "Watching";
    }

    void startW(webseries w,int ep){
            System.out.println("Webseries started: " + w.name);
            his2 = new ArrayList<>();
            his2.add(w);
            watchstatus = "Watching";

    }

    void plan(String name, String subscription, String status, int price){
        this.name = name;
        this.subscription = subscription;
        this.status = status;
        this.price = price;
    }

    void history(){
        System.out.println("History of watched movies and webseries:");
        for (movie m : his1) {
            System.out.println("Movie: " + m.name);
        }
        for (webseries w : his2) {
            System.out.println("Webseries: " + w.name);
        }
    }

    void activate(){
        System.out.println("Subscription activated for " + name + " with " + subscription + " plan.");
        status = "Active";
    }

    void deactivate(){
        System.out.println("Subscription deactivated for " + name + ".");
        status = "Inactive";
    }

public static void main(String[] args) {

        movie m1 = new movie("Interstellar", "Science Fiction", 169);
        movie m2 = new movie("The Dark Knight", "Action", 152);

        episodes e1 = new episodes("The Vanishing", "Science Fiction", 50);
        episodes e2 = new episodes("The Weirdo", "Science Fiction", 48);
        episodes e3 = new episodes("Holly, Jolly", "Science Fiction", 52);

        episodes[] eps = new episodes[3];

        webseries w1 = new webseries(
            "Stranger Things",
            "Science Fiction",
            eps
        );

        w1.add("The Vanishing", "Science Fiction", 50);
        w1.add("The Weirdo", "Science Fiction", 48);
        w1.add("Holly, Jolly", "Science Fiction", 52);

        watcher rahul = new watcher();

        rahul.plan("Rahul", "Premium", "Active", 499);

        rahul.add(m1);
        rahul.add(m2);
        rahul.watchlist2.add(w1);

        rahul.remove(m2);

        System.out.println("Current Watchlist:");

        for (movie m : rahul.watchlist1) {
            System.out.println("Movie: " + m.name);
        }

        for (webseries w : rahul.watchlist2) {
            System.out.println("Web Series: " + w.name);
        }

        rahul.startM(m1);

        rahul.startW(w1, 1);

        System.out.println("\nWatch History:");
        rahul.history();

        rahul.deactivate();

        System.out.println("\nSubscription Status: " + rahul.status);
    }
}


