package com.cfs.mapping.Repository;

import com.cfs.mapping.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Long> {

}
