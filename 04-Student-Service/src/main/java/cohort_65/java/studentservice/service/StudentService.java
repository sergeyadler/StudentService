package cohort_65.java.studentservice.service;

import cohort_65.java.studentservice.dto.NewStudentDto;
import cohort_65.java.studentservice.dto.ScoreDto;
import cohort_65.java.studentservice.dto.StudentDto;
import cohort_65.java.studentservice.dto.UpdateStudentDto;

import java.util.List;
import java.util.Set;

public interface StudentService {

    boolean addStudent(NewStudentDto newStudent);

    StudentDto findStudent(int id);

    StudentDto removeStudent(int id);

    StudentDto updateStudent(UpdateStudentDto updateStudent, int id);



    // advanced


    Boolean addScore(int id, ScoreDto scoreDto);
    List<StudentDto> findStudentsByName(String name);
    Integer getStudentsNamesQuantity(Set<String> names);
    List<StudentDto> getStudentsByExamMinScore(String exam, Integer minScore);



   /* TODO advanced

    @PutMapping("/score/student/{id}")
    public Boolean addScore(@PathVariable int id, @RequestBody ScoreDto scoreDto) {
        return studentService.addScore(id, scoreDto);
    }

    @GetMapping("/students/name/{name}")
    public List<StudentDto> findStudentsByName(@PathVariable String name) {
        return studentService.findStudentsByName(name);
    }

    @PostMapping("/quantity/students")
    public Integer getStudentsNamesQuantity(@RequestBody Set<String> names) {
        return studentService.getStudentsNamesQuantity(names);
    }

    @GetMapping("/students/exam/{exam}/minscore/{minScore}")
    public List<StudentDto> getStudentsByExamMinScore(@PathVariable String exam, @PathVariable Integer minScore) {
        return studentService.getStudentsByExamMinScore(exam, minScore);
    }
    */
}
