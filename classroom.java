class classroom{
    char section;
    int capacity;
    
    static void search(Student[]s){
        for(int i=0;i<s.length;i++){
            if (s[i].marks>65){
                System.out.println(s[i].name);
            }
        }
    }
    
    static Student findTopper(Student[]s)
    {
        int max=0;
        int maxi=0;
        for(int i=0;i<s.length;i++){
            if (s[i].marks > max){
                max=s[i].marks;
                maxi=i;
            }
        }
        return s[maxi];
    }
    
    static Student findRoll(Student[]s,int r){
        int Roll=r;
        
        int index=0;
        for(int i=0;i<s.length;i++){
            if (s[i].rollNumber==r){
                index=i;
            }
        }
        return s[index];
    }
    
    
    
public static void main(String[]s){
    Student a[];
    a=new Student [4];
    Student s1 = new Student(44,"a",53);
    Student s2 = new Student(54,"b",73);
    Student s3= new Student(65,"c",93);
    Student s4 = new Student(67,"d",45);
    a[0]=s1;
    a[1]=s2;
    a[2]=s3;
    a[3]=s4;
    
    for (int i=0;i<a.length;i++){
        System.out.println(a[i].rollNumber+a[i].name+a[i].marks);
    }
    search(a);
    System.out.println("Topper"+(classroom.findTopper(a)).name);
    System.out.println("SEARCHING 44 "+(classroom.findRoll(a,44)).name);
    Student v=classroom.findTopper(a);
    v.payFees();
    
}
}