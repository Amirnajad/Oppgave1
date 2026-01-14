// LesStudenter.java

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

// 1. Definere en klasse for data fra en datafil om studenter basert på strukturen i data
class Student {
    private int id;
    private String name;
    private String program;

    public Student(int id, String name, String program) {
        this.id = id;
        this.name = name;
        this.program = program;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", navn='" + name + "', program='" + program + "'}";
    }
}

// 2. Bruk try-with-resources for sikker filbehandling
public class LesStudenter {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Feil: Filnavn mangler!");
            return;
        }

        try (Scanner leser = new Scanner(new File(args[0]))) {
            while (leser.hasNextLine()) {
                String line = leser.nextLine();
                String[] temp = line.split(",");

                if (temp.length == 3) {
                    int id = Integer.parseInt(temp[0]);
                    String name = temp[1];
                    String program = temp[2];

                    Student s = new Student(id, name, program);
                    System.out.println(s);
                }
            }
        } catch (FileNotFoundException fnfe) {
            fnfe.printStackTrace();
        }
    }
}