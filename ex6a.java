import java.io.*;
import java.util.*;
class ex6a{
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        FileReader fr = new FileReader("phonebook.txt");
        BufferedReader br= new BufferedReader(fr);
        Hashtable<String,String> ht = new Hashtable<>();
        String line,name,phn;
        while((line=br.readLine())!=null){
            String s[] = line.split("\\s+");
            ht.put(s[0],s[1]);
        }
            System.out.println(ht);
            name=sc.next();
            if(ht.containsKey(name)){
                System.err.println("mnu  "+ht.get(name));
            }
            else{
                System.out.println("name no there");
            }
            phn = sc.next();
            if(ht.containsValue(phn)){
                Set<Map.Entry<String,String>> s1=ht.entrySet();
                for(Map.Entry<String,String> e:s1){
                    if(phn.equals(e.getValue())){
                       System.out.println("Name is " + e.getKey()); 
                    }
                }
            }
            else{
                System.err.println("not found");
            }
          

        
          br.close();
    }
}