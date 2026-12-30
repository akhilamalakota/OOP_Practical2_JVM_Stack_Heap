/*
 * Practical session 2 - AM25417406 Object-Oriented Programming with Java
 * Compile a Java program with javac and run it on the JVM, then build a small
 * multi-object program and trace the stack and heap memory used by each object.
 */

class Student {
    // Instance fields live inside each Student object on the HEAP
    private int id;
    private String name;
    private double cgpa;

    public Student(int id, String name, double cgpa) {
        // Parameters (id, name, cgpa) and 'this' are on the STACK frame of this constructor
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    public void display() {
        // 'this' reference is on the STACK frame of display()
        System.out.println("  Student{id=" + id + ", name='" + name + "', cgpa=" + cgpa
                + "}, object identity=" + System.identityHashCode(this));
    }

    public double getCgpa() { return cgpa; }
    public String getName() { return name; }
}

public class MemoryTrace {
    // Static method area (metaspace) holds class metadata and method bytecode
    public static void main(String[] args) {
        // main() STACK FRAME is created here.
        // 'args' reference sits on the stack (args array object is on heap).

        System.out.println("=== Compile and Run ===");
        System.out.println("Compiled with: javac Student.java MemoryTrace.java");
        System.out.println("Run with:      java MemoryTrace\n");

        System.out.println("=== Creating objects (heap allocations) ===");
        Student s1 = new Student(1, "Akhil", 8.7);   // new Student object on HEAP, s1 ref on STACK
        Student s2 = new Student(2, "Diya", 9.1);    // another Student object on HEAP
        Student s3 = s1;                              // s3 points to SAME heap object as s1 (no new object)

        System.out.println("s1:");
        s1.display();
        System.out.println("s2:");
        s2.display();
        System.out.println("s3 (alias of s1):");
        s3.display();

        System.out.println("\n=== Reference comparison ===");
        System.out.println("s1 == s2 : " + (s1 == s2) + "  (different heap objects)");
        System.out.println("s1 == s3 : " + (s1 == s3) + "  (same heap object reference)");

        // A method call creates a new stack frame
        double avg = average(s1.getCgpa(), s2.getCgpa());
        System.out.println("\nAverage CGPA (computed in separate stack frame): " + avg);

        // Making object eligible for GC
        s2 = null; // removes stack reference; Student(2,Diya,9.1) becomes unreachable
        System.out.println("\ns2 set to null -> Diya object is now eligible for Garbage Collection");

        System.out.println("\n=== Stack and Heap Trace (conceptual) ===");
        printTrace();
    }

    static double average(double a, double b) {
        // STACK FRAME: average() with parameters a,b and local variable result
        double result = (a + b) / 2.0;
        return result; // frame removed after return
    }

    static void printTrace() {
        System.out.println("STACK (LIFO, per thread)                         HEAP (shared, GC managed)");
        System.out.println("+----------------------------------------+       +--------------------------------------+");
        System.out.println("| printTrace() frame                     |       | Student object #1                    |");
        System.out.println("|   (no locals)                          |       |   id=1, name=\"Akhil\", cgpa=8.7       |");
        System.out.println("+----------------------------------------+       |   (referenced by s1 and s3)          |");
        System.out.println("| main() frame                           |       +--------------------------------------+");
        System.out.println("|   args  -----------------------------+-------->| String[] args object                 |");
        System.out.println("|   s1    -----------------------------+-------->| (Student #1 above)                   |");
        System.out.println("|   s3    -----------------------------+-------->| (same as s1 - alias)                 |");
        System.out.println("|   s2 = null                            |       +--------------------------------------+");
        System.out.println("|   avg = 8.9                            |       | Student object #2 (unreachable)      |");
        System.out.println("+----------------------------------------+       |   id=2, name=\"Diya\", cgpa=9.1        |");
        System.out.println("                                                 |   eligible for Garbage Collection    |");
        System.out.println("                                                 +--------------------------------------+");
        System.out.println("Method area / Metaspace: Student.class, MemoryTrace.class bytecode, static methods");
    }
}
