class flyingcar extends car{
    int altitude;
    void fly(){
        if (altitude!=100){
            altitude+=100;
            System.out.println("cant fly");
        }
        else{
            System.out.println("can fly");
        }
        
    }
}