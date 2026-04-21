package com.sanjay.app04.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sanjay.app04.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {
	
	abstract Student findByUname(String uname);
	
	abstract Student findByPhone(long phone);

}
