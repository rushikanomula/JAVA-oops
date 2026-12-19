import java.util.*;
class resistor{
    HashMap<String,Integer> c;
    String b1;
    String b2;
    String b3;
    double value;
    public resistor(String b1, String b2, String b3){
        this.b1=b1;
        this.b2=b2;
        this.b3=b3;
        c=new HashMap<>();
        c.put("black",0);
        c.put("brown",1);
        c.put("red",2);
        c.put("orange",3);
        c.put("yellow",4);
        c.put("green",5);
        c.put("blue",6);
        c.put("violet",7);
        c.put("grey",8);
        c.put("white",9);
    }

    String getresistance(){
        int f1=c.get(b1);        
        int f2=c.get(b2);        
        int f3=(int)Math.pow(10,c.get(b3));
        String v1=Integer.toString(f1)+Integer.toString(f2);
        value=Integer.parseInt(v1)*f3;
        value=value/1000;
        return value + "k ohms"; 

    }

    public static void main(String[]s){
        resistor r=new resistor("red","violet","yellow");
        System.out.println(r.getresistance());
    }
}