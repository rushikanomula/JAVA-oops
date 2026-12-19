import java.io.*;
import java.util.*;
class data{
    String plang,id,timestamp;
    data(String plang,String id,String timestamp){
        this.plang=plang;
        this.id=id;
        this.timestamp=timestamp;

    }
}
    class log{
        public static void main(String[] args) throws Exception {
            Scanner sc = new Scanner(System.in);
            FileReader fr= new FileReader("logfile.txt");
            BufferedReader vr = new BufferedReader(fr);
            String line;
            ArrayList <data> al = new ArrayList<>();
            while((line=vr.readLine())!=null){
                String[] d=line.split("\t");
                al.add(new data(d[0],d[1],d[2]));

            }
            int t1,t2,i,j,n=al.size();
            for(i=0;i<n-1;i++){
                for(j=i+1;j<n;j++){
                    if(al.get(i).plang.equals(al.get(j).plang)){
                        t1=Integer.parseInt(al.get(i).timestamp);
                        t2=Integer.parseInt(al.get(j).timestamp);
                        if(t2-t1<=20){
                            al.remove(j);
                            n--;
                        }
                    }
                }
            }

            Map<String,Integer> vote = new LinkedHashMap<>();
            for(data d: al){
                vote.put(d.plang,vote.getOrDefault(d.plang,0)+1);

            }

            for(String k:vote.keySet()){
                System.out.println(k+"    "+vote.get(k));
            }



        }
    }
