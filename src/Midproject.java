import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
import javax.swing.*;
public class Midproject {
    // Create an array list

    static ArrayList<String> students = new ArrayList<>();



    public static void main(String[] args) {



        Scanner in = new Scanner(System.in);



        // Get student information

        System.out.print("Enter Student name: ");

        String name = in.nextLine();



        System.out.print("Enter Student ID number: ");

        String id = in.nextLine();



        System.out.print("Enter Course name: ");

        String course = in.nextLine();



        // Create an array for the grades

        double[] grades = new double[4];



        // Get 4 grades using a loop

        for (int i = 0; i < 4; i++) {



            System.out.print("Enter grade: ");



            if (!in.hasNextDouble()) {

                System.out.println("Invalid grade.");

                return;

            }



            grades[i] = in.nextDouble();



            if (grades[i] < 0 || grades[i] > 100) {

                System.out.println("Grade must be 0-100.");

                return;

            }

        }



        // Calculate results

        double average = calculateAverage(grades);

        String letter = calculateLetter(average);

        double gpa = calculateGPA(letter);

        String standing = academicStanding(gpa);



        // Store student information

        String record = name + "," + id + "," + course

                + "," + average + "," + letter + "," + gpa

                + "," + standing;



        students.add(record);



        // Save information to file

        try {

            PrintWriter output = new PrintWriter(

                    new FileWriter("C:\\Users\\tania\\IdeaProjects\\Homework\\info.txt", true));



            output.println(record);

            output.close();



        } catch (IOException e) {

            System.out.println("File error.");

        }



        // Display results

        System.out.println("\nStudent Results");

        System.out.println("Name: " + name);

        System.out.println("ID: " + id);

        System.out.println("Course: " + course);

        System.out.println("Average: " + average);

        System.out.println("Letter Grade: " + letter);

        System.out.println("GPA: " + gpa);

        System.out.println("Standing: " + standing);



        // Open student lookup window

        studentLookup();



        in.close();

    }



    // Method to calculate Average

    public static double calculateAverage(double[] grades) {



        double sum = 0;



        for (int i = 0; i < grades.length; i++) {

            sum += grades[i];

        }



        return sum / grades.length;

    }



    // Method to calculate Letter grade

    public static String calculateLetter(double average) {



        if (average >= 90) {

            return "A";

        } else if (average >= 80) {

            return "B";

        } else if (average >= 70) {

            return "C";

        } else if (average >= 60) {

            return "D";

        } else {

            return "F";

        }

    }



    // Method to determine GPA using switch

    public static double calculateGPA(String letter) {



        switch (letter) {



            case "A":

                return 4.0;



            case "B":

                return 3.0;



            case "C":

                return 2.0;



            case "D":

                return 1.0;



            default:

                return 0.0;

        }

    }



    // Method to determine academic standing

    public static String academicStanding(double gpa) {



        if (gpa >= 2.0) {

            return "Good Standing";

        } else {

            return "Academic Probation";

        }

    }



    // Method for student lookup using Swing

    public static void studentLookup() {



        String searchID = JOptionPane.showInputDialog(

                "Enter Student ID to search:");



        if (searchID == null) {

            return;

        }



        boolean found = false;



        for (int i = 0; i < students.size(); i++) {



            String[] information = students.get(i).split(",");



            if (information[1].equals(searchID)) {



                JOptionPane.showMessageDialog(null,

                        "Student Found!\n" +

                                "Name: " + information[0] + "\n" +

                                "ID: " + information[1] + "\n" +

                                "Course: " + information[2] + "\n" +

                                "Average: " + information[3] + "\n" +

                                "Letter Grade: " + information[4] + "\n" +

                                "GPA: " + information[5] + "\n" +

                                "Standing: " + information[6]);



                found = true;

            }

        }



        if (!found) {

            JOptionPane.showMessageDialog(null,

                    "Student not found.");

        }

    }

}



