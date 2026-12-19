import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import java.util.stream.Collectors;
class streamapi{
   public static void main(String[] args) {
    
    List<Integer> nums = Arrays.asList(10, 25, 30, 15, 20, 10);
    List<String> names = Arrays.asList("Ravi", "Anil", "Arun", "Krishna", "Ravi");
    List<String> words = Arrays.asList("java", "python", "spring", "react");

    nums.stream().filter((n)-> n%2==0).forEach((n)-> System.out.println(n));
    nums.stream().distinct().forEach((n)-> System.out.println(n));
    nums.stream().sorted().forEach((n)-> System.out.println(n));
    nums.stream().sorted().forEach((n)-> System.out.println(n));
    nums.stream().sorted(Comparator.reverseOrder()).limit(3).forEach((n)-> System.out.println(n));
    int a = nums.stream().mapToInt(Integer::intValue).sum();
    System.out.println(a);
    int ai = nums.stream().reduce(0,Integer::sum);
    
    double avg = nums.stream().mapToInt(Integer :: intValue).average().orElse(0);
    System.out.println(avg);
    int val = nums.stream().sorted(Comparator.reverseOrder()).skip(1).limit(1).findFirst().orElse(0);
    System.out.println(val);
    names.stream().filter((n)->n.startsWith("A")).count();
    System.out.println(names.stream().filter((n)->n.startsWith("A")).count());
    names.stream().map((n)-> n.toUpperCase()).forEach(n -> System.out.println(n));
    names.stream().map((n)-> n.length()).forEach(n -> System.out.print(n));
    System.out.println(names.stream().filter((n)-> n=="rivs").count());
    names.stream().anyMatch((n)-> n.equals("halo"));
    System.out.println(nums.stream().allMatch((n)-> n>0));
    String longname = names.stream().max(Comparator.comparingInt(String::length)).orElse("");
    System.out.println(longname);
    System.out.println(words.stream().collect(Collectors.joining(" , ")));
    Map<String, Long> result = words.stream()
    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    System.out.println(result);
    System.out.println(names.stream().collect(Collectors.groupingBy(n->n.charAt(0))));

    
    System.out.println(nums.stream().collect(Collectors.partitioningBy(n->n%2==0)));
    System.out.println(words.stream().collect(Collectors.toMap(s->s, s->s.length())));
    System.out.println(Stream.of(Arrays.asList(1,2,3),Arrays.asList(4,5,6)).flatMap(List :: stream).collect(Collectors.toList()));
    List as = new Random().ints(10,1,100).boxed().collect(Collectors.toList());
    System.out.println(as);


   
   }

}