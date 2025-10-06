package com.rakib.repository;

import com.rakib.entity.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentModelRepository extends JpaRepository<StudentModel, Long> {
}
