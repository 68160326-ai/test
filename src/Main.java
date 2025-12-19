import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        File f1 = new File("D:\\test\\mark.txt");
        File f2 = new File("D:\\test\\report.txt");

        Scanner s = new Scanner(f1);
        PrintWriter p1 = new PrintWriter(f2);

        int id, mid, fin, hw, total;
        char grade;
        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;

        while (s.hasNext()) {
            id = s.nextInt();
            mid = s.nextInt();
            fin = s.nextInt();
            hw = s.nextInt();
            total = mid + fin + hw;

            if (total > 80) {
                grade = 'A';
                countA++;
            } else if (total > 70) {
                grade = 'B';
                countB++;
            } else if (total > 60) {
                grade = 'C';
                countC++;
            } else if (total > 50) {
                grade = 'D';
                countD++;
            } else {
                grade = 'F';
                countF++;
            }

            System.out.println("Id : " + id + " Mid : " + mid + " Final : " + fin + " Homework : " + hw + " Grade : " + grade);
            p1.println("Id : " + id + " Mid : " + mid + " Final : " + fin + " Homework : " + hw + " Grade : " + grade);
        }

        System.out.println("A : " + countA);
        System.out.println("B : " + countB);
        System.out.println("C : " + countC);
        System.out.println("D : " + countD);
        System.out.println("F : " + countF);

        p1.println("A : " + countA);
        p1.println("B : " + countB);
        p1.println("C : " + countC);
        p1.println("D : " + countD);
        p1.println("F : " + countF);
        p1.close();
    }
}