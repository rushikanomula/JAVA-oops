class Student {
    int rollNumber;
    String name;
    int marks;
	Student(int r , String n , int m)
	{
		rollNumber = r;
        name = n;
        marks = m;
	}

	void payFees()
	{
		System.out.println("Fees Paid");
	}

	void viewResult()
	{
		if(marks > 75)
		System.out.println("Distinction");
		else
			System.out.println("Fail");
	}


    public static void main(String[] args) {
        System.out.println("Hello, Student!");
    }


}