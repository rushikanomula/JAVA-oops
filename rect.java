class rectangle{
    int x1, y1, x2, y2;
    rectangle(int x1,int y1,int x2,int y2){
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    int area(){
        return Math.abs((x1-x2)*(y1-y2));
    }

    rectangle overlap(rectangle r){
        int x = Math.max(x1,r.x1);
        int y = Math.max(y1,r.y1);
        int a = Math.min(x2,r.x2);
        int b = Math.min(y2,r.y2);

        if(x>=a || y>=b){
            return new rectangle(0,0,0,0);}
        return new rectangle(x,y,a,b);
    }

    rectangle overlapall(rectangle[] a){
        if(a.length==0){
            return new rectangle(0,0,0,0);
        }
    rectangle res=a[0];
    for(int i=1;i<a.length;i++){
        res=res.overlap(a[i]);
        if(res.x1==res.x2 || res.y1==res.y2){
            return new rectangle(0,0,0,0);
        }
    
    }
    return res;
    }

    public String toString(){
        return "("+x1+","+y1+")"+"("+x2+","+y2+")";
    }
}
    class squarem extends rectangle{
        squarem(int x,int y,int s){
            super(x,y,x+s,y+s);
        }
    }
class rect{
    public static void main(String[] args) {
        rectangle r1=new rectangle(0,0,4,4);
        rectangle r2=new rectangle(2,2,6,6);
        rectangle r3=new rectangle(1,1,5,5);
        rectangle[] arr={r1,r2,r3};
        System.out.println("Area of r1: "+r1.area());
        System.out.println("Area of r2: "+r2.area());
        System.out.println("Area of r3: "+r3.area());
        System.out.println("Overlap of r1 and r2: "+r1.overlap(r2));
        System.out.println("Overlap of all rectangles: "+r1.overlapall(arr));
        squarem s = new squarem(10, 30, 5);
        System.out.println("Square: " + s);
        System.out.println("Square Area: " + s.area());
    }
}