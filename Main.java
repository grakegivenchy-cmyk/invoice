import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

                String unit1 = "CCS2207";
                String unit2 = "SMA2215";
                String unit3 = "CCS2208";
                String unit4 = "CCS2209";
                String unit5 = "CCS2210";
                String unit6 = "CCS2211";
                String unit7 = "IGS2202";

                // -------- Student 1 (your result) --------
                System.out.println("Enter details for Student 1 (your actual result):");
                System.out.print("Enter full name: ");
                String name1 = input.nextLine();
                System.out.print("Enter registration number: ");
                String reg1 = input.nextLine();

                System.out.println("Enter marks for 7 units (Student 1):");
                System.out.print(unit1 + ": ");
                int s1u1 = input.nextInt();
                System.out.print(unit2 + ": ");
                int s1u2 = input.nextInt();
                System.out.print(unit3 + ": ");
                int s1u3 = input.nextInt();
                System.out.print(unit4 + ": ");
                int s1u4 = input.nextInt();
                System.out.print(unit5 + ": ");
                int s1u5 = input.nextInt();
                System.out.print(unit6 + ": ");
                int s1u6 = input.nextInt();
                System.out.print(unit7 + ": ");
                int s1u7 = input.nextInt();
                input.nextLine(); // consume newline

                int total1 = s1u1 + s1u2 + s1u3 + s1u4 + s1u5 + s1u6 + s1u7;
                double avg1 = total1 / 7.0;

                System.out.println("Student 1 -> Name: " + name1
                        + ", Registration Number: " + reg1);
                System.out.println("  Total Marks: " + total1 + ", Average: " + avg1);
                System.out.println();

                // -------- Student 2 (your result) --------
                System.out.println("Enter details for Student 2 (your actual result):");
                System.out.print("Enter full name: ");
                String name2 = input.nextLine();
                System.out.print("Enter registration number: ");
                String reg2 = input.nextLine();

                System.out.println("Enter marks for 7 units (Student 2):");
                System.out.print(unit1 + ": ");
                int s2u1 = input.nextInt();
                System.out.print(unit2 + ": ");
                int s2u2 = input.nextInt();
                System.out.print(unit3 + ": ");
                int s2u3 = input.nextInt();
                System.out.print(unit4 + ": ");
                int s2u4 = input.nextInt();
                System.out.print(unit5 + ": ");
                int s2u5 = input.nextInt();
                System.out.print(unit6 + ": ");
                int s2u6 = input.nextInt();
                System.out.print(unit7 + ": ");
                int s2u7 = input.nextInt();
                input.nextLine(); // consume newline

                int total2 = s2u1 + s2u2 + s2u3 + s2u4 + s2u5 + s2u6 + s2u7;
                double avg2 = total2 / 7.0;

                System.out.println("Student 2 -> Name: " + name2
                        + ", Registration Number: " + reg2);
                System.out.println("  Total Marks: " + total2 + ", Average: " + avg2);
                System.out.println();

                // -------- Student 3 (sample) --------
                System.out.println("Enter details for Student 3 (sample):");
                System.out.print("Enter full name: ");
                String name3 = input.nextLine();
                System.out.print("Enter registration number: ");
                String reg3 = input.nextLine();

                System.out.println("Enter marks for 7 units (Student 3):");
                System.out.print(unit1 + ": ");
                int s3u1 = input.nextInt();
                System.out.print(unit2 + ": ");
                int s3u2 = input.nextInt();
                System.out.print(unit3 + ": ");
                int s3u3 = input.nextInt();
                System.out.print(unit4 + ": ");
                int s3u4 = input.nextInt();
                System.out.print(unit5 + ": ");
                int s3u5 = input.nextInt();
                System.out.print(unit6 + ": ");
                int s3u6 = input.nextInt();
                System.out.print(unit7 + ": ");
                int s3u7 = input.nextInt();
                input.nextLine(); // consume newline

                int total3 = s3u1 + s3u2 + s3u3 + s3u4 + s3u5 + s3u6 + s3u7;
                double avg3 = total3 / 7.0;

                System.out.println("Student 3 -> Name: " + name3
                        + ", Registration Number: " + reg3);
                System.out.println("  Total Marks: " + total3 + ", Average: " + avg3);
                System.out.println();

                // -------- Student 4 (sample) --------
                System.out.println("Enter details for Student 4 (sample):");
                System.out.print("Enter full name: ");
                String name4 = input.nextLine();
                System.out.print("Enter registration number: ");
                String reg4 = input.nextLine();

                System.out.println("Enter marks for 7 units (Student 4):");
                System.out.print(unit1 + ": ");
                int s4u1 = input.nextInt();
                System.out.print(unit2 + ": ");
                int s4u2 = input.nextInt();
                System.out.print(unit3 + ": ");
                int s4u3 = input.nextInt();
                System.out.print(unit4 + ": ");
                int s4u4 = input.nextInt();
                System.out.print(unit5 + ": ");
                int s4u5 = input.nextInt();
                System.out.print(unit6 + ": ");
                int s4u6 = input.nextInt();
                System.out.print(unit7 + ": ");
                int s4u7 = input.nextInt();
                input.nextLine(); // consume newline

                int total4 = s4u1 + s4u2 + s4u3 + s4u4 + s4u5 + s4u6 + s4u7;
                double avg4 = total4 / 7.0;

                System.out.println("Student 4 -> Name: " + name4
                        + ", Registration Number: " + reg4);
                System.out.println("  Total Marks: " + total4 + ", Average: " + avg4);
                System.out.println();

                // -------- Student 5 (sample) --------
                System.out.println("Enter details for Student 5 (sample):");
                System.out.print("Enter full name: ");
                String name5 = input.nextLine();
                System.out.print("Enter registration number: ");
                String reg5 = input.nextLine();

                System.out.println("Enter marks for 7 units (Student 5):");
                System.out.print(unit1 + ": ");
                int s5u1 = input.nextInt();
                System.out.print(unit2 + ": ");
                int s5u2 = input.nextInt();
                System.out.print(unit3 + ": ");
                int s5u3 = input.nextInt();
                System.out.print(unit4 + ": ");
                int s5u4 = input.nextInt();
                System.out.print(unit5 + ": ");
                int s5u5 = input.nextInt();
                System.out.print(unit6 + ": ");
                int s5u6 = input.nextInt();
                System.out.print(unit7 + ": ");
                int s5u7 = input.nextInt();

                int total5 = s5u1 + s5u2 + s5u3 + s5u4 + s5u5 + s5u6 + s5u7;
                double avg5 = total5 / 7.0;

                System.out.println("Student 5 -> Name: " + name5
                        + ", Registration Number: " + reg5);
                System.out.println("  Total Marks: " + total5 + ", Average: " + avg5);

        System.out.println("                                                     Dedan Kimathi University of Technology");
        System.out.println("                                                        School of Computer Science and IT");
        System.out.println("                                                          Department of Computer Science");
        System.out.println("                                                            Academic Year: 2024/2025");
        System.out.println("                                                      STUDENT MARKSHEET (SECOND YEAR RESULTS)");



        System.out.println("\n\n===================================================================================================================================================================================");
        System.out.println("                                                            STUDENT MARKS REPORT");
        System.out.println("===================================================================================================================================================================================");
        System.out.printf("%-18s | %-18s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-7s | %-7s%n",
                "Name", "Reg Number", "CCS2207", "SMA2215", "CCS2208", "CCS2209", "CCS2210", "CCS2211", "IGS2202", "Total", "Average");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

        System.out.printf("%-18s | %-18s | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-7d | %.2f%n",
                name1, reg1, s1u1, s1u2, s1u3, s1u4, s1u5, s1u6, s1u7, total1, avg1);

        System.out.printf("%-18s | %-18s | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-7d | %.2f%n",
                name2, reg2, s2u1, s2u2, s2u3, s2u4, s2u5, s2u6, s2u7, total2, avg2);

        System.out.printf("%-18s | %-18s | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-7d | %.2f%n",
                name3, reg3, s3u1, s3u2, s3u3, s3u4, s3u5, s3u6, s3u7, total3, avg3);

        System.out.printf("%-18s | %-18s | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-7d | %.2f%n",
                name4, reg4, s4u1, s4u2, s4u3, s4u4, s4u5, s4u6, s4u7, total4, avg4);

        System.out.printf("%-18s | %-18s | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-7d | %.2f%n",
                name5, reg5, s5u1, s5u2, s5u3, s5u4, s5u5, s5u6, s5u7, total5, avg5);

        System.out.println("===================================================================================================================================================================================");
    }
}

