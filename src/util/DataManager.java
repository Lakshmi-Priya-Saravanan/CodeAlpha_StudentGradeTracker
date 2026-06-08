package util;

import model.Student;

import java.io.*;
import java.util.ArrayList;

public class DataManager {

    private static final String FILE_NAME =
            "students.dat";

    public static void saveData(
            ArrayList<Student> students
    ) {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream(
                                    FILE_NAME
                            )
                    );

            out.writeObject(students);

            out.close();

        } catch (Exception ignored) {
        }
    }

    public static ArrayList<Student> loadData() {

        try {

            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(
                                    FILE_NAME
                            )
                    );

            ArrayList<Student> students =
                    (ArrayList<Student>)
                            in.readObject();

            in.close();

            return students;

        } catch (Exception ex) {

            return new ArrayList<>();
        }
    }
}