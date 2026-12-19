import java.util.*;
import java.util.stream.Collectors;
@FunctionalInterface
interface square{
    int processk(int a);
}
@FunctionalInterface
interface greet{
    void sayhi();
}
class prodratingcompare{

    public static  void main(String[]s){
        new Comparator<Integer>() {public int compare(Integer a, Integer b) {
                Integer c=a-b;
                System.out.println("a");
                return c;
            }};
        square si = (int a)->{
            if(a%2==0){
                return a*a;
            }
            return 0;
        };

        greet g=()->{
            System.out.println("Hello KMIT");

        };
        System.out.println(si.processk(60));
        g.sayhi();

        List<Integer> l= Arrays.asList(1,2,3,4,5,6,7,8,9);
         l.stream().map((n)->n*n).filter((n)->n<25).forEach((n)->System.out.println(n));
    
        l.forEach((n)->System.out.print(n));
        
        Set<Integer> unique = l.stream()
    .collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println(unique);
        }

    }
