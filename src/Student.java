
public class Student {

    private int studentId;
    private String studentName;
    private int[] marks;

    public Student(int studentId, String studentName, int[] marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks.clone();
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public int[] getMarks() {
        return marks.clone();
    }

    public void updateMarks(int[] marks) {
        this.marks = marks.clone();
    }

    public int calculateTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    public double calculateAverage() {
        return (double) calculateTotal() / marks.length;
    }

    public int getHighestMark() {
        int highest = marks[0];

        for (int mark : marks) {
            highest = Math.max(highest, mark);
        }

        return highest;
    }

    public int getLowestMark() {
        int lowest = marks[0];

        for (int mark : marks) {
            lowest = Math.min(lowest, mark);
        }

        return lowest;
    }

    public String calculateGrade() {
        double average = calculateAverage();

        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";

        return "F";
    }

    public String getResult() {
        for (int mark : marks) {
            if (mark < 35) {
                return "FAIL";
            }
        }

        return "PASS";
    }
}
