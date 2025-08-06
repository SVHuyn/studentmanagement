import java.util.*;

public class StudentManager {
    private Map<String, Student> students = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public void inputStudent() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter marks (0-100): ");
        double marks;
        try {
                marks = Double.parseDouble(scanner.nextLine().trim());
                if (marks < 0 || marks > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                    return;
                }
        } catch (NumberFormatException e) {
            System.out.println("Invalid marks format.");
            return;
        }

        addStudent(id, name, marks);
    }

    public void addStudent(String id, String name, double marks) {
        try {

            if (id.isEmpty()) {
                System.out.println("ID cannot be empty.");
                return;
            }
            if (students.containsKey(id)) {
                System.out.println("Student with this ID already exists.");
                return;
            }


            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
                return;
            }

            Student student = new Student(id, name, marks);
            students.put(id, student);
            System.out.println("Student added successfully.");
        } catch (Exception e) {
            System.out.println("Error occurred while adding student.");
        }
    }

    public void editStudent() {
        try {
            System.out.print("Enter ID to edit: ");
            String id = scanner.nextLine().trim();
            Student student = students.get(id);
            if (student == null) {
                System.out.println("Student not found.");
                return;
            }

            System.out.print("New name: ");
            String newName = scanner.nextLine().trim();
            if (newName.isEmpty()) {
                System.out.println("Name cannot be empty.");
                return;
            }

            System.out.print("New marks (0-100): ");
            double newMarks;
            try {
                newMarks = Double.parseDouble(scanner.nextLine().trim());
                if (newMarks < 0 || newMarks > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                    return;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid marks format.");
                return;
            }

            student.setName(newName);
            student.setMarks(newMarks);
            System.out.println("Student updated successfully.");
        } catch (Exception e) {
            System.out.println("Error occurred while editing student.");
        }
    }

    public void deleteStudent() {
        try {
            System.out.print("Enter ID to delete: ");
            String id = scanner.nextLine().trim();
            if (students.remove(id) != null) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Student not found.");
            }
        } catch (Exception e) {
            System.out.println("Error occurred while deleting student.");
        }
    }

    public void searchStudent() {
        try {
            System.out.print("Enter ID to search: ");
            String id = scanner.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("ID cannot be empty.");
                return;
            }

            if (students.isEmpty()) {
                System.out.println("No students to search.");
                return;
            }

            // Convert map values to sorted list
            List<Student> sortedList = new ArrayList<>(students.values());
            sortByID(sortedList, 0, sortedList.size() - 1);

            // Perform binary search
            int result = binarySearch(sortedList, id, 0, sortedList.size() - 1);

            if (result != -1) {
                System.out.println(sortedList.get(result));
            } else {
                System.out.println("Student not found.");
            }

        } catch (Exception e) {
            System.out.println("Error occurred while searching for student.");
        }
    }
private void sortByID(List<Student> list, int low, int high) {
        if (low < high) {
            int pi = partitionByID(list, low, high);
            sortByID(list, low, pi - 1);
            sortByID(list, pi + 1, high);
        }
    }
private int partitionByID(List<Student> list, int low, int high) {
        Student pivot = list.get(high);
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (list.get(j).getId().compareTo(pivot.getId()) < 0) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }
    private int binarySearch(List<Student> list, String id, int low, int high) {
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (list.get(mid).getId().equals(id)) {
                return mid; // Found
            }
            if (list.get(mid).getId().compareTo(id) < 0) {
                low = mid + 1; // Search in right half
            } else {
                high = mid - 1; // Search in left half
            }
        }
        return -1; // Not found
    }


    public void sortStudentsByMarks() {
        try {
            if (students.isEmpty()) {
                System.out.println("No students to sort.");
                return;
            }
            List<Student> list = new ArrayList<>(students.values());
            quickSort(list, 0, list.size() - 1);

            for (Student s : list) {
                System.out.println(s);
            }
        } catch (Exception e) {
            System.out.println("Error occurred while sorting students.");
        }

    }

    private void quickSort(List<Student> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private int partition(List<Student> list, int low, int high) {
        Student pivot = list.get(high);
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (list.get(j).getMarks() < pivot.getMarks()) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    public void displayAllStudents() {
        try {
            if (students.isEmpty()) {
                System.out.println("No students to display.");
            } else {
                for (Student s : students.values()) {
                    System.out.println(s);
                }
            }

        } catch (Exception e) {
            System.out.println("Error occurred while displaying students.");
        }

    }
}