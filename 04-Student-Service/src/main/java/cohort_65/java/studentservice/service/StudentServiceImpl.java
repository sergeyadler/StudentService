package cohort_65.java.studentservice.service;

import cohort_65.java.studentservice.dao.StudentRepository;
import cohort_65.java.studentservice.dto.NewStudentDto;
import cohort_65.java.studentservice.dto.ScoreDto;
import cohort_65.java.studentservice.dto.StudentDto;
import cohort_65.java.studentservice.dto.UpdateStudentDto;
import cohort_65.java.studentservice.dto.exception.StudentNotFoundException;
import cohort_65.java.studentservice.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentRepository studentRepository;

    @Override
    public boolean addStudent(NewStudentDto newStudent) {
        if (studentRepository.findById(newStudent.getId()).isPresent()) {
            return false;
        }
        Student student = new Student(newStudent.getId(), newStudent.getFirstName(), newStudent.getLastName(), new HashMap<>());
        studentRepository.save(student);
        return true;
    }

    @Override
    public StudentDto findStudent(int id) {
        Student student = studentRepository.findById(id).orElseThrow(StudentNotFoundException::new);
        return new StudentDto(student.getId(), student.getFirstName(), student.getLastName(), student.getScores());
    }

    @Override
    public StudentDto removeStudent(int id) {
        Student student = studentRepository.findById(id).orElseThrow(StudentNotFoundException::new);
        studentRepository.deleteById(id);
        return new StudentDto(student.getId(), student.getFirstName(), student.getLastName(), student.getScores());

    }

    @Override
    public StudentDto updateStudent(UpdateStudentDto updateStudent, int id) {
        Student student = studentRepository.findById(id).orElseThrow(StudentNotFoundException::new);
        if (updateStudent.getFirstName() != null) {
            student.setFirstName(updateStudent.getFirstName());
        }
        if (updateStudent.getLastName() != null) {
            student.setLastName(updateStudent.getLastName());
        }
        studentRepository.save(student);
        return new StudentDto(student.getId(), student.getFirstName(), student.getLastName(), student.getScores());
    }

    @Override
    public Boolean addScore(int id, ScoreDto scoreDto) {
        Student student = studentRepository.findById(id).orElseThrow(StudentNotFoundException::new);
        if (scoreDto == null || scoreDto.getExam() == null || scoreDto.getScore() == null) {
            return false;
        }
        student.getScores().put(scoreDto.getExam(), scoreDto.getScore());
        studentRepository.save(student);
        return true;
    }

    @Override
    public List<StudentDto> findStudentsByName(String name) {
        if (name == null) return List.of();
        return studentRepository.findAll().stream()
                .filter(s ->
                        (s.getFirstName() != null && s.getFirstName().equalsIgnoreCase(name)) ||
                                (s.getLastName() != null && s.getLastName().equalsIgnoreCase(name))
                )
                .sorted()
                .map(student -> new StudentDto(student.getId(), student.getFirstName(), student.getLastName(), student.getScores()))
                .collect(Collectors.toList());
    }

    @Override
    public Integer getStudentsNamesQuantity(Set<String> names) {
        if (names == null || names.isEmpty()) return 0;
        return (int) studentRepository.findAll().stream().filter(student -> names.contains(student.getName())).count();
    }
//    @Override
//    public Integer getStudentsNamesQuantity(Set<String> names) {
//        return Math.toIntExact(studentRepository.findAll().stream()
//                .filter(student -> names.contains(student.getFirstName()))
//                .count());
//    }

    @Override
    public List<StudentDto> getStudentsByExamMinScore(String exam, Integer minScore) {
        if (exam == null || minScore == null) return List.of();

        return studentRepository.findAll().stream()
                .filter(student -> student.getScores() != null && student.getScores().containsKey(exam))
                .filter(student -> {
                    Integer score = student.getScores().get(exam);
                    return score >= minScore;
                })
                .map(student -> new StudentDto(student.getId(), student.getFirstName(), student.getLastName(), student.getScores()))
                .collect(Collectors.toList());
    }

//    @Override
//    public List<StudentDto> getStudentsByExamMinScore(String exam, Integer minScore) {
//        return studentRepository.findAll()
//                .stream()
//                .filter(student -> student.getScores().get(exam) != null
//                        && student.getScores().get(exam) >= minScore)
//                .map(student -> new StudentDto(student.getId(),student.getFirstName(), student.getLastName(), student.getScores()))
//                .toList();
//    }
}
