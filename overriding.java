class overriding {
    // parent class
    void parent() {
        System.out.println("This is parent class");
    }
}
class child extends overriding {
    //child class overriding the parent class
    void parent() {
        System.out.println("This is child class");
    }
    public static void main(String[] args) {
        overriding obj = new child();
        obj.parent();
    }
}
