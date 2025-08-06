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

    @ParameterizedTest(name = "Add student - {0}")
    @MethodSource("addStudentTestCases")
    void testAddStudent(TestCase testCase) {
        provideInput(testCase.input());
        studentManager.addStudent();
        String output = outputStream.toString();
        Assertions.assertTrue(output.contains(testCase.expectedOutput()));
    }

    @Test
    @DisplayName("Test adding duplicate student")
    void testAddDuplicateStudent() {
        // First addition
        String input1 = "S001\nJohn Doe\n85.5\n";
        provideInput(input1);
        studentManager.addStudent();
        outputStream.reset();

        // Second addition with same ID
        String input2 = "S001\nJane Doe\n90.0\n";
        provideInput(input2);
        studentManager.addStudent();
        String output = outputStream.toString();

        Assertions.assertTrue(output.contains("Student with this ID already exists"));
    }
}
