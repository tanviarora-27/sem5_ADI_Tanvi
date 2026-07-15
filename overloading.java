public class overloading {
    // on the basis of number of parameters
    void std1() {
        System.out.println("Student with no parameters");
    }

    void std1(String name) {
        System.out.println("One parameter for student: " + name);
    }

    void std1(String name, int rollnumber) {
        System.out.println("Two parameters for student: " + name+ ", " + rollnumber);
    }

    public static void main(String[] args) {
        overloading obj = new overloading();
        obj.std1();
        obj.std1("Tanvi");
        obj.std1("Tanvi", 4897);
    }
}   