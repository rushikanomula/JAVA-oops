import java.util.*;
import java.util.stream.*;
import java.util.function.*;

class stream2{
   public static void main(String[] args) {
    
    List<Integer> nums = Arrays.asList(10, 25, 30, 15, 20, 10);
    List<String> names = Arrays.asList("Ravi", "Anil", "Arun", "Krishna", "Ravi");
    List<String> words = Arrays.asList("java", "python", "spring", "react");

    nums.stream().filter((n)-> n%2==0).forEach((n)-> System.out.println(n));
    nums.stream().distinct().collect(Collectors.toList());
    nums.stream().sorted().forEach((n)-> System.out.println(n));
    nums.stream().sorted().forEach((n)-> System.out.println(n));
    

   
   }

}