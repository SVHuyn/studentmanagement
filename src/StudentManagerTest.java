import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.stream.Stream;

public class StudentManagerTest {
    private StudentManager studentManager;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    record TestCase(String description, String input, String expectedOutput) {}

    @BeforeEach
    void setUp() {
        studentManager = new StudentManager();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    private void provideInput(String data) {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(data.getBytes());
        System.setIn(inputStream);
    }

    private static Stream<TestCase> addStudentTestCases() {
        return Stream.of(
                new TestCase(
                        "Valid input",
                        "S001\nJohn Doe\n85.5\n",
                        "Student added successfully"
                ),
                new TestCase(
                        "Empty ID",
                        "\nJohn Doe\n85.5\n",
                        "ID cannot be empty"
                ),
                new TestCase(
                        "Empty name",
                        "S001\n\n85.5\n",
                        "Name cannot be empty"
                ),
                new TestCase(
                        "Invalid marks format",
                        "S001\nJohn Doe\nabc\n",
                        "Invalid marks format"
                ),
                new TestCase(
                        "Marks out of range",
                        "S001\nJohn Doe\n101\n",
                        "Marks must be between 0 and 100"
                )
        );
    }
    @Test
    @DisplayName("Test direct addStudent method - valid input")
    void testAddStudentDirect() {
        studentManager.addStudent("S001", "John Doe", 85.5);
        String output = outputStream.toString();
        Assertions.assertTrue(output.contains("Student added successfully"));
    }

    @Test
    @DisplayName("Test addStudent with empty ID")
    void testAddStudentEmptyId() {
        studentManager.addStudent("", "John Doe", 85.5);
        String output = outputStream.toString();
        Assertions.assertTrue(output.contains("ID cannot be empty"));
    }

    @Test
    @DisplayName("Test addStudent with empty name")
    void testAddStudentEmptyName() {
        studentManager.addStudent("S001", "", 85.5);
        String output = outputStream.toString();
        Assertions.assertTrue(output.contains("Name cannot be empty"));
    }

    @Test
    @DisplayName("Test addStudent with duplicate ID")
    void testAddStudentDuplicateId() {
        // Add first student
        studentManager.addStudent("S001", "John Doe", 85.5);
        outputStream.reset();

        // Try to add student with same ID
        studentManager.addStudent("S001", "Jane Doe", 90.0);
        String output = outputStream.toString();
        Assertions.assertTrue(output.contains("Student with this ID already exists"));
    }

    @ParameterizedTest(name = "Test addStudent with marks = {0}")
    @MethodSource("marksTestCases")
    void testAddStudentMarks(double marks, String expectedMessage) {
        studentManager.addStudent("S001", "John Doe", marks);
        String output = outputStream.toString();
        Assertions.assertTrue(output.contains(expectedMessage));
    }

    private static Stream<org.junit.jupiter.params.provider.Arguments> marksTestCases() {
        return Stream.of(
                org.junit.jupiter.params.provider.Arguments.of(-1.0, "Marks must be between 0 and 100"),
                org.junit.jupiter.params.provider.Arguments.of(101.0, "Marks must be between 0 and 100"),
                org.junit.jupiter.params.provider.Arguments.of(0.0, "Student added successfully"),
                org.junit.jupiter.params.provider.Arguments.of(100.0, "Student added successfully"),
                org.junit.jupiter.params.provider.Arguments.of(85.5, "Student added successfully")
        );
    }
}
