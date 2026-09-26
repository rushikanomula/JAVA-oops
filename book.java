class book {

    static class Stu {
        int rollNumber;
        String name;
        int marks;
        int bookid;

        Stu(int r, String n, int m) {
            rollNumber = r;
            name = n;
            marks = m;
        }

        Book borrowBook(Book[] b, int id) {
            int mi = 0;

            for (int i = 0; i < b.length; i++) {
                if (b[i].id == id) {
                    mi = i;
                }
            }

            return b[mi];
        }
    }

    static class Book {
        int id;
        String name;

        Book(int r, String n) {
            id = r;
            name = n;
        }
    }

    public static void main(String[] s) {

        Book a1[];
        a1 = new Book[3];

        a1[0] = new Book(12, "A");
        a1[1] = new Book(142, "B");
        a1[2] = new Book(132, "C");

        Stu s1 = new Stu(1, "Name", 90);

        Book v = s1.borrowBook(a1, 142);

        System.out.println(v.name);
    }
}