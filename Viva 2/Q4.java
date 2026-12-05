import java.util.Scanner;

public class Q4GradebookManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Enter number of students
        System.out.print("Enter number of students: ");
        int count = sc.nextInt();
        if (count < 1 || count > 20) {
            System.out.println("Number of students must be between 1 and 20.");
            return;
        }

        String[] names = new String[count];
        double[][] marks = new double[count][3]; // columns: quiz, test, exam
        double[] totals = new double[count];

        for (int i = 0; i < count; i++) {
            boolean valid;
            do {  
                System.out.print("Student " + (i + 1) + " name, quiz, test, exam: ");  //print all names and marks
                names[i] = sc.next();
                marks[i][0] = sc.nextDouble();
                marks[i][1] = sc.nextDouble();
                marks[i][2] = sc.nextDouble();

                valid = isValidMark(marks[i][0]) && isValidMark(marks[i][1]) && isValidMark(marks[i][2]);  //check validity for each mark
                if (!valid) System.out.println("Invalid marks. Please re-enter.");
            }
            while (!valid);  //user only have to re-enter when marks are invalid
            totals[i] = weightedTotal(marks[i][0], marks[i][1], marks[i][2]);
        }

        System.out.println("--- Gradebook ---");
        displayTable(names, marks, totals, count);

        System.out.println("--- Class Averages ---");
        String[] titles = {"Quiz", "Test", "Exam"};
        for (int col = 0; col < 3; col++) {
            double average = columnAverage(marks, count, col);  //store average
            int top = highestIndex(marks, count, col);  //store highest mark for each column
            System.out.printf("%s : %.2f (highest: %s, %.1f)%n",
                    titles[col], average, names[top], marks[top][col]);
        }

        System.out.println("--- Ranking ---");
        String[] rankNames = new String[count];
        double[] rankTotals = new double[count];
        for (int i = 0; i < count; i++) {
            rankNames[i] = names[i];
            rankTotals[i] = totals[i];
        }
        sortDescending(rankNames, rankTotals, count);
        for (int i = 0; i < count; i++) {
            System.out.printf("%d. %-13s%.2f%n", i + 1, rankNames[i], rankTotals[i]);
        }

        displayWeak(names, marks, count);
    }

    //Method to check validity of marks
    public static boolean isValidMark(double mark) {
        return mark >= 0 && mark <= 100;
    }

    //Method to calculate total weighted mark based on marks of quiz, test and exam
    public static double weightedTotal(double quiz, double test, double exam) {
        return (quiz * 20 + test * 30 + exam * 50) / 100;
    }

    //Method to evaluate the grade based on marks of weighted total
    public static char getGrade(double total) {
        if (total >= 80) {
            return 'A';
        } else if (total >= 70) {
            return 'B';
        } else if (total >= 60) {
            return 'C';
        } else if (total >= 50) {
            return 'D';
        }
        return 'F';
    }

    //Method to calculate average for each subject
    public static double columnAverage(double[][] marks, int count, int col) {
        double sum = 0;
        for (int i = 0; i < count; i++) {  //loop by each row with same subject
            sum += marks[i][col];
        }
        return sum / count;
    }

    //Method to find array index of highest mark
    public static int highestIndex(double[][] marks, int count, int col) {
        int top = 0;
        for (int i = 1; i < count; i++) {
            if (marks[i][col] > marks[top][col]) {
                top = i;
            }
        }
        return top;
    }

    // Bubble sort: swaps only when strictly smaller, so ties keep their order
    public static void sortDescending(String[] names, double[] totals, int count) {
        for (int pass = 0; pass < count - 1; pass++) {
            for (int i = 0; i < count - 1 - pass; i++) {
                if (totals[i] < totals[i + 1]) {
                    //sort marks
                    double tempTotal = totals[i];  //store initial left
                    totals[i] = totals[i + 1];  //right replace left
                    totals[i + 1] = tempTotal;  //stored initial left replace right

                    //sort name
                    String tempName = names[i];
                    names[i] = names[i + 1];
                    names[i + 1] = tempName;
                }
            }
        }
    }

    public static void displayTable(String[] names, double[][] marks, double[] totals,
            int count) {
        System.out.printf("%-14s%-8s%-8s%-8s%-7s%s%n",
                "Name", "Quiz", "Test", "Exam", "Total", "Grade");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-14s%-8.1f%-8.1f%-8.1f%-7.2f%c%n",
                    names[i], marks[i][0], marks[i][1], marks[i][2],
                    totals[i], getGrade(totals[i]));
        }
    }

    public static void displayWeak(String[] names, double[][] marks, int count) {
        System.out.print("Below 40 in at least one component: ");
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (marks[i][0] < 40 || marks[i][1] < 40 || marks[i][2] < 40) {
                if (found) {  //if previously print someone before
                    System.out.print(", ");  //to seperate the name of previous student
                }
                System.out.print(names[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.print("None");
        }
        System.out.println();
    }
}
