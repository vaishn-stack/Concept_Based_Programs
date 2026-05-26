import java.io.*;
import java.util.Scanner;

public class StudentFile {

    // Method to write data into file
    public static void writeData() {
        try {
            FileWriter fw = new FileWriter("students.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            bw.write(roll + "," + name + "," + marks);
            bw.newLine();

            bw.close();
            System.out.println("Data written successfully!\n");

        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    // Method to read data from file
    public static void readData() {
        try {
            FileReader fr = new FileReader("students.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;
            System.out.println("\nStudent Records:");
            while ((line = br.readLine()) != null) {
                String data[] = line.split(",");
                System.out.println("Roll No: " + data[0] +
                                   ", Name: " + data[1] +
                                   ", Marks: " + data[2]);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n1. Write Data");
            System.out.println("2. Read Data");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    writeData();
                    break;
                case 2:
                    readData();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}