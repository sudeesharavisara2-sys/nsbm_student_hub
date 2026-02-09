
package com.nsbm.studenthub.service.impl;
import com.nsbm.studenthub.entity.Student;
import com.nsbm.studenthub.repository.StudentRepository;
import com.nsbm.studenthub.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
 private final StudentRepository repo;
 public Student save(Student s){return repo.save(s);}
 public Page<Student> getAll(int page,int size,String sortBy){
   return repo.findAll(PageRequest.of(page,size,Sort.by(sortBy)));
 }
}
