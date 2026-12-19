import java.util.*;
class count{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String w =sc.next();
        Map<Character,Integer> r = new HashMap<>();
        r=fcount(w);
        System.out.println(r);
    }

    public static Map<Character,Integer> fcount(String str){
        Map<Character,Integer> map = new LinkedHashMap<Character,Integer>();
        for(int i=0;i<str.length();i++){
            int c=map.getOrDefault(str.charAt(i), 0)+1;
            map.put(str.charAt(i),c);

        }
        return map;
    }
}