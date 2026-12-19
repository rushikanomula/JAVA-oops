import java.util.*;
class Employee{
    String ename;
    int ep;
    Employee(String ename,int ep){
        this.ename=ename;
        this.ep=ep;
    }

    public String toString(){
        return ename+"   "+ep;
    }
}
    class excomp implements Comparator<Employee>{
        public int compare(Employee a,Employee b){
            return a.ep-b.ep;
        }

    }

   
    class empl{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            ArrayList<Employee> ar = new ArrayList<Employee>();
            Employee e1 = new Employee("a",33);
            Employee e2 = new Employee("a",13);
            ar.add(e1);
            ar.add(e2);
            Collections.sort(ar,new excomp());
            System.out.println("Sorted employee list "+ar);


        }
    }
