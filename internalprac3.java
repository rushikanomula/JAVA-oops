import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;
class Project { 
int projectId;    
String projectName;    
String domain;    
int hours;    
int score; 

Project(int projectId,    String projectName,    String domain,    int hours,    int score){
this.projectId=projectId;    
this.projectName=projectName;    
this.domain=domain;    
this.hours=hours;    
this.score=score;

}} 
class Employee {  
int empId;    

String empName;   
 String department;  
  List<Project> projects = new ArrayList<>(); 
Employee( int empId,    String empName,    String department){
this.empName=empName;
this.department=department;
this.empId=empId;
}
} 



class internalprac3{
static Map<Integer, Employee> emp = new HashMap<>();

static void addc(int id,Employee ee){
if(emp.containsKey(id)){
System.out.println("Employee ID already exists");
return;}
emp.put(id,ee);
System.out.println("Employee registered successfully");
}



static void find(int id){
if(emp.containsKey(id)){
Employee ci = emp.get(id);
System.out.println("Employee: "+ci.empName);
for(Project e: ci.projects){
System.out.println(e.projectName+"         "+e.projectId);
}
return;}

System.out.println("Employee not found");
}


static void addp(int id,int pid,Project p){
if(emp.containsKey(id)){
Employee ci = emp.get(id);
if(ci.projects.contains(p)){System.out.println("Project already allotted");
return;}
ci.projects.add(p);
System.out.println("Project allotted successfully");
}

System.out.println("Employee not found");
}



static void update(int id,int pid,int score){
if(emp.containsKey(id)){
Employee ci = emp.get(id);
if(ci.projects.stream().anyMatch(p->p.projectId==pid)){
if(score<0){System.out.println("Invalid score");
return;}

for(Project e: ci.projects){
if(e.projectId==pid){
e.score=score;
}

}
System.out.println("Score updated successfully");

return;}

System.out.println("Project not found");
return;
}

System.out.println("Employee not found");
}



static void removec(int id,int pid){
if(emp.containsKey(id)){
Employee ci = emp.get(id);
if(ci.projects.stream().anyMatch(pi->pi.projectId==pid)){
ci.projects.removeIf(pi->pi.projectId==pid);
System.out.println(" removed successfully");
return;}

System.out.println("Project not found");
return;
}

System.out.println("Employee not found");
}


static void removee(int id){
if(emp.containsKey(id)){
Employee ci = emp.get(id);
if(ci.projects.isEmpty()){
emp.remove(id);
System.out.println(" removed successfully");
return;}

System.out.println("Project not null");
return;
}

System.out.println("Employee not found");
}



static void mapinfo(){
System.out.println(emp.size());
System.out.println(emp.isEmpty());
for(Employee e: emp.values())
System.out.println(e.empId+"  "+e.empName);
}










public static void main(String[]s){
Employee e1= new Employee(101,"ravs","CSE");
Employee e2= new Employee(102,"riavs","CSE");

addc(101,e1);
addc(101,e1);

Project p1 = new Project(501, "AI Chatbot", "AI", 120, 90);
Project p2 = new Project(502, "E-Commerce Website", "Web Development", 100, 85);
Project p3 = new Project(503, "Fraud Detection", "Machine Learning", 150, 95);
Project p4 = new Project(504, "Library Management", "Java", 80, 78);
Project p5 = new Project(505, "Hospital Management", "Database", 90, 88);
Project p6 = new Project(506, "Weather App", "Mobile Development", 60, 82);

addp(101,501,p1);
addp(101,502,p2);
addp(10,501,p1);
addp(101,501,p1);


find(101);

update(101,501,90);
update(101,501,-90);

removec(101,501);
removec(101,501);

addc(102,e2);
removee(102);
removee(101);


mapinfo();


//api

List<String> hi= emp.values().stream().filter(c->c.department.equals("CSE")).map(c->c.empName).sorted().collect(Collectors.toList());
System.out.println(hi);


System.out.println(emp.values().stream().flatMap(c->c.projects.stream()).map(c->c.projectName).sorted().collect(Collectors.toSet()));

Map<Integer, Integer> employeeHours =emp.values().stream().collect(Collectors.toMap(e->e.empId,e->e.projects.stream().mapToInt(ei->ei.hours).sum())); 

employeeHours.forEach((a,b)->System.out.println(a+"  =  "+b));

Map<Integer, Double> employeeAverages = emp.values().stream().collect(Collectors.toMap(e->e.empId,e->e.projects.stream().mapToDouble(ei->ei.score).average().orElse(0.0)));
employeeAverages.forEach((a,b)->System.out.println(a+"  "+b));

emp.values().stream()
    .flatMap(e -> e.projects.stream())
    .sorted(Comparator.comparingInt((Project p) -> p.score).reversed())
    .limit(3)
    .forEach(p -> System.out.println(p.projectName + " " + p.score));

Map<Integer, Long> projectHeadcount = emp.values().stream()
    .flatMap(e -> e.projects.stream())
    .collect(Collectors.groupingBy(
        p -> p.projectId,
        Collectors.counting()
    ));


System.out.println(projectHeadcount);

Map<String, List<String>> projectTeams = emp.values().stream()
    .flatMap(c -> c.projects.stream()
        .map(p -> Map.entry(p.projectName, c.empName)))
    .collect(Collectors.groupingBy(
        e -> e.getKey(),
        Collectors.mapping(e -> e.getValue(), Collectors.toList())
    ));

projectTeams.forEach((a,b) -> System.out.println(a + "  " + b));

}
}