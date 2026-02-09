
package com.nsbm.studenthub.service;
import com.nsbm.studenthub.entity.Student;
import org.springframework.data.domain.Page;
public interface StudentService {
 Student save(Student s);
 Page<Student> getAll(int page,int size,String sortBy);
}
