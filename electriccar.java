
class electriccar extends car{
    int battery;
    void batterlevel(){
        System.out.println(this.battery);
    }
    
    void charge(){
        battery+=100;
    }


    void batterycapacity(){

        System.out.println(batterylevel);
    }

    void drivingrange(){
        System.err.println(milage);
    }

    
    electriccar(int level,int battery,int range,int speed){
        super(speed);
        battery=batterycapacity;
        range=milage;
        speed=maxspeed;
        battery=batterylevel;

    }

}