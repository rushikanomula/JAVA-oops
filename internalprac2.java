
import java.util.*;
import java.util.stream.*;
import java.util.stream.Collectors;
class Course {
    int courseId;
    String courseName;
    String category;
    int credits;
    int marks;

    Course(int courseId, String courseName, String category, int credits, int marks) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.category = category;
        this.credits = credits;
        this.marks = marks;
    }
}

class Student {
    int studentId;
    String studentName;
    String department;
    List<Course> courses = new ArrayList<>();

    Student(int studentId, String studentName, String department) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
    }
}

class internalprac2 {
    static Map<Integer, Student> s = new HashMap<>();

    static void register(int id, Student cust) {
        if (s.containsKey(id)) {
            System.out.println("Cant add");
            return;
        }
        s.put(id, cust);
        System.out.println("added");
    }

static void find(int id) {
        if (s.containsKey(id)) {
Student stu=s.get(id);
            System.out.println("found +"+stu.studentName);
return;
        }

        System.out.println("not found");
    }

static void registerCourse(int id,int pid, Course cust) {
Student stu=s.get(id);
if(s.containsKey(id)){
if(stu.courses.stream().anyMatch(p->p.courseId==pid)){
System.out.println("alrready there");
return;
}
stu.courses.add(cust);
System.out.println("added success");
return;}
else{
System.out.println("not exists id");
    }}


static void updatemarks(int id,int pid, int marks) {
Student stu=s.get(id);
if(s.containsKey(id)){
if(stu.courses.stream().anyMatch(p->p.courseId==pid)){
if(marks<0){System.out.println("invalid"); 
return;}
for(Course c: stu.courses){
if(c.courseId==pid){
c.marks=marks;

}}

System.out.println("marks updated");
return;
}
System.out.println("no course");

return;}
else{
System.out.println("no student");
    }}


static void dels(int id,int cid) {
        if (s.containsKey(id)) {
Student stu=s.get(id);
stu.courses.removeIf(c->c.courseId==cid);
            System.out.println("removed");

return;
        }

        System.out.println("not found");
    }



static void delc(int id) {
        if (s.containsKey(id)) {
Student stu=s.get(id);
if(stu.courses==null){
s.remove(id);
System.out.println("removed s");
return;}
System.out.println("course there");
}
    }

static void mapinfo(){
System.out.println(s.size());
System.out.println(s.keySet());
System.out.println(s.isEmpty());
}







public static void main(String[] args) {

        register(101, new Student(101, "Ravi", "CSE"));

        s.get(101).courses.add(
            new Course(501, "Java", "Programming", 4, 85)
        );
Course c1= new Course(501, "Java", "Programming", 4, 85);
Course c2= new Course(511, "Java", "Programming", 4, 85);

find(101);
find(102);

registerCourse(101,501,c1);
registerCourse(101,511,c1);
registerCourse(10,501,c1);

updatemarks(101,501,80);
updatemarks(101,51,80);
updatemarks(101,501,-80);

register(102, new Student(102, "Kavi", "CSE"));
registerCourse(101,501,c1);

dels(102,501);
dels(102,50);
dels(103,501);


delc(102);
delc(103);
delc(101);


System.out.println(s.values().stream().filter(c->c.department.equals("CSE")).sorted(Comparator.comparing(s->s.studentName)).collect(Collectors.toList()));

System.out.println(s.values().stream().filter(c->c.department.equals("CSE")).flatMap(c-> c.courses.stream()).sorted(Comparator.comparing(s->s.courseName)).collect(Collectors.toList()));

Map<Integer, Integer> studentCredits = s.values().stream().collect(Collectors.toMap(c->c.studentId,c->c.courses.stream().mapToInt(cl->cl.credits).sum()));

studentCredits.forEach((a,b)-> System.out.println(a+"   "+b));



Map<String, Double> studentAverages = s.values().stream().collect(Collectors.toMap(c->c.studentName,c->c.courses.stream().mapToDouble(cl->cl.marks).average().orElse(0.0)));
 
studentAverages.forEach((a,b)-> System.out.println(a+"   "+b));

studentAverages.entrySet().stream().sorted(Map.Entry.<String, Double>comparingByValue().reversed()).limit(3).forEach(e -> System.out.println(e.getKey() + "   " + e.getValue()));

  
Map<Integer, Long> courseEnrollments = s.values().stream().flatMap(c->c.courses.stream()).collect(Collectors.groupingBy(c->c.courseId,Collectors.counting()));

courseEnrollments.forEach((a,b)-> System.out.println(a+"   "+b));


Map<Integer, List<String>> courseStudents = s.values().stream()
    .flatMap(c -> c.courses.stream()
        .map(ci -> Map.entry(ci.courseId, c.studentName)))
    .collect(Collectors.groupingBy(
        e -> e.getKey(),
        Collectors.mapping(e -> e.getValue(), Collectors.toList())
    ));

courseStudents.forEach((a,b)-> System.out.println(a+"   "+b));

System.out.println(s.values().stream().flatMap(c->c.courses.stream()).anyMatch(c->c.marks<10));

System.out.println(s.values().stream().anyMatch(c->c.courses.isEmpty()));

System.out.println(s.values().stream().flatMap(c->c.courses.stream()).anyMatch(c->c.marks>100));



  }
}
