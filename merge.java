import java.util.*;
class merge{
    static String mergea(String w1,String w2){
        StringBuilder sb = new StringBuilder();
        int i=0,j=0;
        while(i<w1.length() && j<w2.length()){
            sb.append(w1.charAt(i));
            sb.append(w2.charAt(j));
            i++;
            j++;
        }

        while(i<w1.length()){
            sb.append(w1.charAt(i));
            i++;
        }
        
        while(j<w2.length()){
            sb.append(w2.charAt(j));
            j++;
        }
        
        return sb.toString();
    }
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            String w1=sc.next();
            String w2=sc.next();
            System.out.println(mergea(w1,w2));
        }



    }
