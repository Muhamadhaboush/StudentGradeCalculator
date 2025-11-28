import java.util.Scanner;

public class GradeCalculater {

	private static double readGrade(Scanner scanner, String message) {
		System.out.print(message);
		return scanner.nextDouble();
	}

	private static double calculateAverage(double v1, double v2, double f) {
		return (v1 * 0.30) + (v2 * 0.30) + (f * 0.40);
	}

	private static void printStudentInfo(String name, String course, double average) {

		System.out.println("Student : " + name);
		System.out.println("Course  : " + course);
		System.out.println("Average : " + average);
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("STUDENT GRADE SYSTEM");

		System.out.print("Enter your name: ");
		String name = scanner.nextLine();

		System.out.print("Enter your course name: ");
		String course = scanner.nextLine();

		double vize1 = readGrade(scanner, "Enter Midterm 1 grade: ");
		double vize2 = readGrade(scanner, "Enter Midterm 2 grade: ");
		double finalNote = readGrade(scanner, "Enter Final grade: ");

		double average = calculateAverage(vize1, vize2, finalNote);

		printStudentInfo(name, course, average);

		if (average >= 60) {
			System.out.println("Status : PASSED  Congratulations!");
		} else {
			System.out.println("Status : FAILED  You can take the Make-Up Exam.");

			double butNote = readGrade(scanner, "Enter your Make-Up  grade: ");
			double finalAverage = calculateAverage(vize1, vize2, butNote);

			if (finalAverage >= 60) {
				System.out.println("Status : PASSED with Make-Up  Well done!");
			} else {
				System.out.println("Status : FAILED AGAIN  See you next year...");
			}
		}

		scanner.close();
	}

}
