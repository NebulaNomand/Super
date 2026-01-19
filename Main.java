// Superclass
class Superclass {
    int number = 56;
}

// Child class / subclass / derived class
class Subclass extends Superclass {
    // The same variable 'number' is declared in Subclass
    int number = 96;

    void printNumber() {
        System.out.println(number);
        // System.out.println(super.number);
    }
}

class Main {
    public static void main(String args[]) {
        Subclass sub = new Subclass();
        sub.printNumber();
    }
}
