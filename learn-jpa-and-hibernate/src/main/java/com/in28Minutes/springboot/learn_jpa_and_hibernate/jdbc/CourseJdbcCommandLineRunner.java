package com.in28Minutes.springboot.learn_jpa_and_hibernate.jdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.in28Minutes.springboot.learn_jpa_and_hibernate.course.Course;

@Component
public class CourseJdbcCommandLineRunner implements CommandLineRunner{

//	@Autowired
//	private CourseJdbcRepository courseJdbcRepository;
	
	@Override
	public void run(String... args) throws Exception {
//		courseJdbcRepository.insert(new Course(1,"Azure", "in28Minutes"));
//		courseJdbcRepository.insert(new Course(2,"AWS", "in28Minutes"));
//		courseJdbcRepository.insert(new Course(3,"Springboot", "in28Minutes"));
//		
//		courseJdbcRepository.delete(1);
//		
//		System.out.println(courseJdbcRepository.findById(2));
//		System.out.println(courseJdbcRepository.findById(3));
	}

}	
