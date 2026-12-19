/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;

public class valpaper
{
   
    
    
    

static int m( Map<String,String> m1, Map<String,String> m2){
    int c=0;
    for( Map.Entry<String,String> m:m1.entrySet()){
        for( Map.Entry<String,String> l:m2.entrySet()){
            if(m.getKey().equals(l.getKey()) && m.getValue().equals(l.getValue())){
                c++;
            }
        }
    }
    return c;
    

    
}



    public static void main(String[] args) throws Exception {
	Map<String,String> ch=new LinkedHashMap<>();
    Scanner sc = new Scanner(System.in);
    for(int i=0;i<5;i++){
        String line = sc.nextLine();
    String[] s=line.split("\\s+");
        ch.put(s[0],s[1]);
    }
    
    Map<String,String> ch1=new LinkedHashMap<>();
    for(int i=0;i<5;i++){
        String line = sc.nextLine();
    String[] s=line.split("\\s+");
        ch1.put(s[0],s[1]);
    }
    
    System.out.println(m(ch,ch1));
    

}
}
