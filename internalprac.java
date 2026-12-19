
import java.util.*;

class PrintRequest {
    int RequestID;
    String sname;
    String dname;
    int pages;
    String status;
    boolean completed;

    PrintRequest(int RequestID, String sname, String dname, int pages) {
        this.RequestID = RequestID;
        this.sname = sname;
        this.dname = dname;
        this.pages = pages;
        this.completed = false;
        this.status = "PENDING";
    }
}

class PrintServer {
    Queue<PrintRequest> qu = new LinkedList<>();
    boolean shutdown = false;

    synchronized void request(PrintRequest pr) {
        System.out.println(pr.sname + " submitted request " + pr.RequestID);
        qu.add(pr);
        notifyAll();
    }

    synchronized void line() throws InterruptedException {
        while (qu.isEmpty() && !shutdown) {
            System.out.println("Waiting for requests");
            wait();
        }
    }

    void printing() throws InterruptedException {
        PrintRequest pr = null;

        synchronized(this) {
            Iterator<PrintRequest> itr = qu.iterator();

            if (itr.hasNext()) {
                pr = itr.next();
                itr.remove();
            }
        }

        if (pr == null) {
            return;
        }

        System.out.println("Printer started printing " + pr.dname);

        Thread.sleep(pr.pages * 500);

        System.out.println("Printed " + pr.dname);

        synchronized(this) {
            pr.completed = true;
            pr.status = "COMPLETED";
            notifyAll();
        }
    }

    synchronized void waitForCompletion(PrintRequest pr)
            throws InterruptedException {
        while (!pr.completed) {
            wait();
        }
    }

    synchronized void stopServer() {
        shutdown = true;
        notifyAll();
    }
}

class Student extends Thread {
    PrintRequest pr;
    PrintServer ps;

    Student(PrintServer ps, int RequestID, String sname,
            String dname, int pages) {
        this.ps = ps;
        this.pr = new PrintRequest(RequestID, sname, dname, pages);
    }

    public void run() {
        try {
            ps.request(pr);
            ps.waitForCompletion(pr);

            System.out.println(pr.sname +
                    " collected the document and left");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Printer extends Thread {
    PrintServer ps;

    Printer(PrintServer ps) {
        this.ps = ps;
    }

    public void run() {
        try {
            while (true) {
                ps.line();

                synchronized(ps) {
                    if (ps.qu.isEmpty() && ps.shutdown) {
                        break;
                    }
                }

                ps.printing();
            }

            System.out.println("Printer stopped");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class internalprac {
    public static void main(String[] s) throws InterruptedException {
        PrintServer server = new PrintServer();

        Student[] students = {
            new Student(server, 101, "Ravi", "Assignment.pdf", 3),
            new Student(server, 102, "Anil", "ProjectReport.pdf", 5),
            new Student(server, 103, "Priya", "Resume.pdf", 2),
            new Student(server, 104, "Sneha", "LabRecord.pdf", 4)
        };

        Printer printer = new Printer(server);

        System.out.println("Print Server Started");
        printer.start();

        for (Student student : students) {
            student.start();
        }

        for (Student student : students) {
            student.join();
        }

        System.out.println("All student requests completed");

        server.stopServer();
        printer.join();

        System.out.println("Print Server Shut Down");
    }
}
