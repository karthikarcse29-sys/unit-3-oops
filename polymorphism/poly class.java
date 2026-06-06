class StudentDetails {
    String name;
    int marks;

    public void calculateResult() {
        System.out.println("Calculating result...");
    }
}

class UGStudent extends StudentDetails {
    public void calculateResult() {
        System.out.println("UG Student Result");
        if (marks >= 50) {
            System.out.println(name + " has Passed.");
        } else {
            System.out.println(name + " has Failed.");
        }
    }
}

class PGStudent extends StudentDetails {
    public void calculateResult() {
        System.out.println("PG Student Result");
        if (marks >= 60) {
            System.out.println(name + " has Passed.");
        } else {
            System.out.println(name + " has Failed.");
        }
    }
}