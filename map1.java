
import java.util.*;

public class map1
{
	public static void main(String[] args) {
	    Map<Integer,String> m = new TreeMap<>();
	    m.put(101,"a");
	    m.put(101,"b");
	    m.put(10,"a");
	    System.out.println(m.entrySet());
	    
	    for(Map.Entry<Integer,String> e: m.entrySet()){
            System.out.println(e.getKey());
        }
        Iterator<Map.Entry<Integer,String>> itr = m.entrySet().iterator();
        while(itr.hasNext()){
            Map.Entry<Integer,String> s1 = itr.next();
            if(s1.getKey()>10){
                itr.remove();
            }
        }
        System.out.println(m.entrySet());
	    m.put(101,"b");
	    Iterator<String> itr1=m.values().iterator();
	    while(itr1.hasNext()){
	        String l = itr1.next();
	        if(l=="a"){
	            itr1.remove();
	        }
	    }
        System.out.println(m.entrySet());
        
	    m.put(12,"a");
	    m.put(10,"c");
        List<Map.Entry<Integer,String>> l= new ArrayList<>(m.entrySet());
        l.sort(Map.Entry.<Integer,String>comparingByValue().thenComparing(Map.Entry.comparingByKey()));
        System.out.println(l);
        Map<Integer,String> m1 = new LinkedHashMap<>();
        for(Map.Entry<Integer,String> e: l){
            m1.put(e.getKey(),e.getValue());
        }
        System.out.println(m1);
        l.sort(
            (a,b)->{
                int cmp =b.getValue().compareTo(a.getValue());
                return cmp != 0 ? cmp : a.getKey().compareTo(b.getKey());
            }
            );
        Map<Integer,String> m2 = new LinkedHashMap<>();
        
        for(Map.Entry<Integer,String> e: l){
            m2.put(e.getKey(),e.getValue());
        }
        
        System.out.println(m2);
        
        
	    
	    
	   
}
	
}
