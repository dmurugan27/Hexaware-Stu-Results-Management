package src;

import src.Student;

@FunctionalInterface
public interface MarksFilter {

    boolean filter(Student student);
}