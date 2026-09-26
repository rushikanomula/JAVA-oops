import java.util.ArrayList;
class guest{
    String name;
    String avalability;
    int ri;
    room[] r;
    ArrayList<room> ro=new ArrayList<room>();

    guest(String name){
        this.name = name;
    }

    void bookRoom(room r){

        r.status="booked";
        r.avalability="not available";
        ri++;
        ro.add(r);


    }

    void cancelRoom(room r){
        this.ri=r.roomno;
        r.status="not booked";
        r.avalability="available";

    }

    void info(room r){
        System.out.println("Guest name: "+name);
        System.out.println("Room number: "+ri);
        System.out.println("Room status: "+r.status);
        System.out.println("Room availability: "+r.avalability);
    
    }

    void payment(){
        System.out.println("Payment done for room number: "+ri);
    }

    void checkin(){
        System.out.println("Checked in to room number: "+ri);
    }

    void checkout(){
        System.out.println("Checked out from room number: "+ri);
        r[ri].status="not booked";
        r[ri].avalability="available";
        ri--;
    }


public static void main(String[] args) {
        room r1 = new room(101, "Standard", "not booked");
room r2 = new room(202, "Deluxe", "not booked");
room r3 = new room(303, "Suite", "not booked");

room[] rooms = {r1, r2, r3};

hotel h = new hotel("Grand Palace", "John Doe");

guest g = new guest("Rahul");

g.bookRoom(r2);
g.info(r2);




}
}