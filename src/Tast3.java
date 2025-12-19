import java.io.File;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Tast3 {


    static class Acc {
        int n = 0;
        long sum = 0;
        double sumSq = 0.0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        void add(int x) {
            n++;
            sum += x;
            sumSq += (double) x * x;
            if (x > max) max = x;
            if (x < min) min = x;
        }

        double avg() {
            return (n == 0) ? 0.0 : (double) sum / n;
        }


        double sdSample() {
            if (n <= 1) return 0.0;
            double mean = avg();
            // variance = (Σx^2 - n*mean^2) / (n-1)
            double var = (sumSq - n * mean * mean) / (n - 1);
            if (var < 0) var = 0;
            return Math.sqrt(var);
        }
    }

    static class Overall {
        Acc mid = new Acc();
        Acc fin = new Acc();
        Acc hw  = new Acc();
        Acc tot = new Acc();
        int[] gradeCnt = new int[5];
    }

    static Overall overall = new Overall();

    static char gradeFrom(int total) {
        if (total >= 80) return 'A';
        if (total >= 70) return 'B';
        if (total >= 60) return 'C';
        if (total >= 50) return 'D';
        return 'F';
    }

    static void processGroup(File inFile, PrintWriter out, String groupName) throws FileNotFoundException {

        int countA = 0, countB = 0, countC = 0, countD = 0, countF = 0;


        Acc midAcc = new Acc();
        Acc finAcc = new Acc();
        Acc hwAcc  = new Acc();
        Acc totAcc = new Acc();

        out.println(groupName);
        out.println("ID     midterm(30)   final(30)   assignment(40)   total(100)   grade");
        System.out.println(groupName);
        System.out.println("ID     midterm(30)   final(30)   assignment(40)   total(100)   grade");

        try (Scanner sc = new Scanner(inFile)) {
            while (sc.hasNext()) {
                int id = sc.nextInt();
                int mid = sc.nextInt();
                int fin = sc.nextInt();
                int hw  = sc.nextInt();
                int total = mid + fin + hw;
                char grade = gradeFrom(total);


                switch (grade) {
                    case 'A': countA++; break;
                    case 'B': countB++; break;
                    case 'C': countC++; break;
                    case 'D': countD++; break;
                    default:  countF++; break;
                }


                midAcc.add(mid);
                finAcc.add(fin);
                hwAcc.add(hw);
                totAcc.add(total);


                overall.mid.add(mid);
                overall.fin.add(fin);
                overall.hw.add(hw);
                overall.tot.add(total);


                switch (grade) {
                    case 'A': overall.gradeCnt[0]++; break;
                    case 'B': overall.gradeCnt[1]++; break;
                    case 'C': overall.gradeCnt[2]++; break;
                    case 'D': overall.gradeCnt[3]++; break;
                    default:  overall.gradeCnt[4]++; break;
                }

                String line = String.format("%-6d %-12d %-10d %-15d %-11d %c",
                        id, mid, fin, hw, total, grade);

                out.println(line);
                System.out.println(line);
            }
        }


        out.printf("Max      %12d %10d %15d %11d%n", midAcc.max, finAcc.max, hwAcc.max, totAcc.max);
        out.printf("Min      %12d %10d %15d %11d%n", midAcc.min, finAcc.min, hwAcc.min, totAcc.min);
        out.printf("Average  %12.2f %10.2f %15.2f %11.2f%n", midAcc.avg(), finAcc.avg(), hwAcc.avg(), totAcc.avg());
        out.printf("SD       %12.2f %10.2f %15.2f %11.2f%n", midAcc.sdSample(), finAcc.sdSample(), hwAcc.sdSample(), totAcc.sdSample());

        System.out.printf("Max      %12d %10d %15d %11d%n", midAcc.max, finAcc.max, hwAcc.max, totAcc.max);
        System.out.printf("Min      %12d %10d %15d %11d%n", midAcc.min, finAcc.min, hwAcc.min, totAcc.min);
        System.out.printf("Average  %12.2f %10.2f %15.2f %11.2f%n", midAcc.avg(), finAcc.avg(), hwAcc.avg(), totAcc.avg());
        System.out.printf("SD       %12.2f %10.2f %15.2f %11.2f%n", midAcc.sdSample(), finAcc.sdSample(), hwAcc.sdSample(), totAcc.sdSample());

        out.println("---------------------");
        out.println("Grade Summary");
        out.println("A = " + countA);
        out.println("B = " + countB);
        out.println("C = " + countC);
        out.println("D = " + countD);
        out.println("F = " + countF);
        out.println("====================================================");

        System.out.println("---------------------");
        System.out.println("Grade Summary");
        System.out.println("A = " + countA);
        System.out.println("B = " + countB);
        System.out.println("C = " + countC);
        System.out.println("D = " + countD);
        System.out.println("F = " + countF);
        System.out.println("====================================================");
    }

    static void writeAllGroupsSummary(PrintWriter out) {
        out.println("All Groups");
        out.println(" ");

        out.printf("Max      %12d %10d %15d %11d%n", overall.mid.max, overall.fin.max, overall.hw.max, overall.tot.max);
        out.printf("Min      %12d %10d %15d %11d%n", overall.mid.min, overall.fin.min, overall.hw.min, overall.tot.min);
        out.printf("Average  %12.2f %10.2f %15.2f %11.2f%n", overall.mid.avg(), overall.fin.avg(), overall.hw.avg(), overall.tot.avg());
        out.printf("SD       %12.2f %10.2f %15.2f %11.2f%n", overall.mid.sdSample(), overall.fin.sdSample(), overall.hw.sdSample(), overall.tot.sdSample());

        out.println("---------------------");
        out.println("Grade Summary For All Three Groups");
        out.println("A = " + overall.gradeCnt[0]);
        out.println("B = " + overall.gradeCnt[1]);
        out.println("C = " + overall.gradeCnt[2]);
        out.println("D = " + overall.gradeCnt[3]);
        out.println("F = " + overall.gradeCnt[4]);
        out.println("====================================================");

        System.out.println("All Groups");
        System.out.printf("Max      %12d %10d %15d %11d%n", overall.mid.max, overall.fin.max, overall.hw.max, overall.tot.max);
        System.out.printf("Min      %12d %10d %15d %11d%n", overall.mid.min, overall.fin.min, overall.hw.min, overall.tot.min);
        System.out.printf("Average  %12.2f %10.2f %15.2f %11.2f%n", overall.mid.avg(), overall.fin.avg(), overall.hw.avg(), overall.tot.avg());
        System.out.printf("SD       %12.2f %10.2f %15.2f %11.2f%n", overall.mid.sdSample(), overall.fin.sdSample(), overall.hw.sdSample(), overall.tot.sdSample());

        System.out.println("---------------------");
        System.out.println("Grade Summary For All Three Groups");
        System.out.println("A = " + overall.gradeCnt[0]);
        System.out.println("B = " + overall.gradeCnt[1]);
        System.out.println("C = " + overall.gradeCnt[2]);
        System.out.println("D = " + overall.gradeCnt[3]);
        System.out.println("F = " + overall.gradeCnt[4]);
        System.out.println("====================================================");
    }

    public static void main(String[] args) throws FileNotFoundException {
        File f1 = new File("D:\\test\\mark1.txt");
        File f2 = new File("D:\\test\\mark2.txt");
        File f3 = new File("D:\\test\\mark3.txt");
        File outFile = new File("D:\\test\\reportAll.txt");


        try (PrintWriter out = new PrintWriter(outFile)) {
            processGroup(f1, out, "Group 1");
            processGroup(f2, out, "Group 2");
            processGroup(f3, out, "Group 3");


            writeAllGroupsSummary(out);
        }

        System.out.println("Done -> " + outFile.getAbsolutePath());
    }
}
