package com.rakib.service;

import com.rakib.entity.StudentModel;
import com.rakib.repository.StudentModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentModelService {


    private final StudentModelRepository studentModelRepository;



    public StudentModel saveStudent(StudentModel student) {
        return studentModelRepository.save(student);
    }

    public List<StudentModel> getAllStudent(){
        return studentModelRepository.findAll();
    }

    public Optional<StudentModel> getStudentById(Long id){
        return studentModelRepository.findById(id);


    }



    public void deleteStudent(Long id) {
        studentModelRepository.deleteById(id);
    }

}
