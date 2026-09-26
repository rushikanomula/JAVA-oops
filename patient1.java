import java.util.ArrayList;
class patient1{

class Medication{
    String name;
    int dose;
    String frequency;
    String duration;

    Medication(String name, int dose, String frequency, String duration){
        this.name=name;
        this.dose=dose;
        this.frequency=frequency;
        this.duration=duration;
    }
}

class Diagnosis{
    String name;
    String description;
    String date;
    String doctorName;

    Diagnosis(String name, String description, String date, String doctorName){
        this.name=name;
        this.description=description;
        this.date=date;
        this.doctorName=doctorName;
    }
}

class labreport{
    String testName;
    String result;
    String date;
    String doctorName;

    labreport(String testName, String result, String date, String doctorName){
        this.testName=testName;
        this.result=result;
        this.date=date;
        this.doctorName=doctorName;
    }
}




class patient{
    String name;
    int age;
    String disease;
    ArrayList<Medication> medicines= new ArrayList<>();
    ArrayList<Diagnosis> diagnosis=new ArrayList<>();
    ArrayList<labreport> labReports=new ArrayList<>();
    void addMed(Medication med){
        medicines.add(med);
    }

    void stopMed(Medication med){
        medicines.remove(med);
    }

    void addDiagnosis(Diagnosis diag){
        diagnosis.add(diag);
    }

    void addLabReport(labreport report){
        labReports.add(report);
    }
    
    void info(){
        System.out.println("Patient Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Disease: "+disease);
        System.out.println("Medications:");
        for(Medication med:medicines){
            System.out.println("Name: "+med.name+", Dose: "+med.dose+", Frequency: "+med.frequency+", Duration: "+med.duration);
        }
        for(Diagnosis diag:diagnosis){
            System.out.println("Diagnosis Name: "+diag.name+", Description: "+diag.description+", Date: "+diag.date+", Doctor Name: "+diag.doctorName);
        }
        for(labreport report:labReports){
            System.out.println("Lab Report Test Name: "+report.testName+", Result: "+report.result+", Date: "+report.date+", Doctor Name: "+report.doctorName);
        }
    }
}

public static void main(String[] args){
    patient p1=new patient();
    p1.name="John Doe";
    p1.age=30;
    p1.disease="Diabetes";

    Medication med1=new Medication("Metformin", 500, "Twice a day", "6 months");
    p1.addMed(med1);

    Diagnosis diag1=new Diagnosis("Type 2 Diabetes", "High blood sugar levels", "2023-01-15", "Dr. Smith");
    p1.addDiagnosis(diag1);

    labreport report1=new labreport("Blood Sugar Test", "Normal", "2023-01-20", "Dr. Smith");
    p1.addLabReport(report1);

    p1.info();
}
}

