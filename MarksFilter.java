import src.Student;
import src.StudentAnalyticsService;
import src.StudentRepository;

import java.util.List;

public class ResultAnalyticsMain {

    public static void main(String[] args) {

        StudentRepository repository =
                new StudentRepository();

        List<Student> students =
                repository.getStudents();

        StudentAnalyticsService service =
                new StudentAnalyticsService();

        service.processData(students);
    }
}