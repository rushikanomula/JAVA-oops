class car {
    String brand;
    String model;
    int speed;
    int batterylevel;
    int batterycapacity;
    int milage;
    int maxspeed;


    void start() {
        System.out.println("Car started");
    }

    void accelerate() {
        if (speed<maxspeed){
            
        speed = speed + 20;
        System.out.println("Speed: " + speed);

        }

        else{
            System.out.println("NO MORE");
        }
    }

    void stop() {
        speed = 0;
        System.out.println("Car stopped");
    }

    void brakes(){
        speed-=10;
        System.out.println("Speed: " + speed);
    } 

    void current(){
        speed+=0;
    }

    car(int speed){
        speed=maxspeed;
    }


    public static void main(String[]s){
        electriccar te=new electriccar(80,500,200,80);
        electriccar to=new electriccar(80,500,200,80);
        to.accelerate(); 
        to.accelerate(); 
        to.accelerate();

        te.accelerate();
        te.accelerate();
        te.accelerate();
        te.accelerate();
        te.accelerate();
        te.accelerate();
        te.accelerate();
        te.accelerate();
        
    }
}