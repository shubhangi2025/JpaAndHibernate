package com.in28Minutes.springboot.learn_jpa_and_hibernate.springdatajpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.in28Minutes.springboot.learn_jpa_and_hibernate.course.Course;

public interface SpringDataJpaRepository extends JpaRepository<Course, Long> {

	List<Course> findByAuthor(String name);
	
	Course findByName(String name);
}
