package cohort_65.java.studentservice.dao;

import cohort_65.java.studentservice.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Set;
import java.util.stream.Stream;


public interface StudentRepository extends MongoRepository<Student,Integer> {
        Stream<Student> findByFirstNameIgnoreCase(String name);

        Integer countByFirstNameIn(Set<String> names);

    @Query(value = """
    {
      "$expr": {
        "$and": [
          { "$ne":  [ { "$getField": { "field": ?0, "input": "$scores" } }, null ] },
          { "$gte": [ { "$getField": { "field": ?0, "input": "$scores" } }, ?1 ] }
        ]
      }
    }
    """)
    Stream<Student> findByExamMinScore(String exam, int minScore);

}
