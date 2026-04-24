public class StudentGradeCalculator {
    public static void main(String[] args) {
        String studentName = "Kabita";
        int[] marks = {82, 91, 76, 88, 95};

        printHeader(studentName);
        printMarks(marks);

        int total = calculateTotal(marks);
        double average = calculateAverage(marks);
        char grade = calculateGrade(average);

        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Grade: " + grade);

        if (grade == 'A' || grade == 'B' || grade == 'C') {
            System.out.println(studentName + " performed well.");
        } else {
            System.out.println(studentName + " should keep practicing.");
        }
    }

    public static void printHeader(String studentName) {
        System.out.println("Student Grade Calculator");
        System.out.println("Student Name: " + studentName);
        System.out.println("----------------------------");
    }

    public static void printMarks(int[] marks) {
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }
        System.out.println("----------------------------");
    }

    public static int calculateTotal(int[] marks) {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    public static double calculateAverage(int[] marks) {
        return (double) calculateTotal(marks) / marks.length;
    }

    public static char calculateGrade(double average) {
        if (average >= 90) {
            return 'A';
        } else if (average >= 80) {
            return 'B';
        } else if (average >= 70) {
            return 'C';
        } else if (average >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
