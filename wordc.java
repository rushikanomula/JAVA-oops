
import java.util.*;

class wordc
{
    Map<String,Integer> m=new HashMap<String,Integer>();
    class valc implements Comparator<String>{
        public int compare(String s1,String s2){
            int cmp=m.get(s2).compareTo(m.get(s1));
            if(cmp==0){
                return s1.compareTo(s2);
            }
            return cmp;

        }
    }

    void mostc(){
        Scanner sc = new Scanner(System.in);
        String s= sc.nextLine();
        String [] a=s.split(" ");
        for(int i=0;i<a.length;i++){
            String x=a[i];
            int c=m.getOrDefault(x,0)+1;
            m.put(x,c);
        }

        Map<String,Integer> m1 =new TreeMap<>(new valc());
        for(Map.Entry<String,Integer> l1: m.entrySet()){
            m1.put(l1.getKey(),l1.getValue());
        }
            for(Map.Entry<String,Integer> l2: m.entrySet()){

                System.out.println(l2.getKey()+"  ");
            }
        
    }

        public static void main(String[]s){
            wordc a=new wordc();
            a.mostc();
        }


    }