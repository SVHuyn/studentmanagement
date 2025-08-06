import lombok.*;

@NoArgsConstructor // create ctor with 0 param
@Data // set or get value for each fields in class
public class Student {
    private String id;
    private String name;
    private double marks;
    private String rank;

    public Student(String id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.rank = calculateRank(marks);
    }

    private String calculateRank(double marks) {
        if (marks < 5.0) return "Fail";
        else if (marks < 6.5) return "Medium";
        else if (marks < 7.5) return "Good";
        else if (marks < 9.0) return "Very Good";
        else return "Excellent";
    }

    public void setMarks(double marks) {
        this.marks = marks;
        this.rank = calculateRank(marks); // Update rank when marks change
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Marks: %.2f | Rank: %s", id, name, marks, rank);
    }

}
