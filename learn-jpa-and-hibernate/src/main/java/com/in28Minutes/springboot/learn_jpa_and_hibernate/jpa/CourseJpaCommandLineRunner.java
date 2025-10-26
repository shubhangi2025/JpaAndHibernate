package com.in28Minutes.springboot.learn_jpa_and_hibernate.jpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.in28Minutes.springboot.learn_jpa_and_hibernate.course.Course;

@Component
public class CourseJpaCommandLineRunner implements CommandLineRunner{

//	@Autowired
//	private CourseJpaRepository courseJpaRepository;
	
	@Override
	public void run(String... args) throws Exception {
//		courseJpaRepository.insert(new Course(1,"Azure jpa", "in28Minutes"));
//		courseJpaRepository.insert(new Course(2,"AWS jpa", "in28Minutes"));
//		courseJpaRepository.insert(new Course(3,"Springboot jpa", "in28Minutes"));
//		
//		courseJpaRepository.deleteById(1);
//		
//		System.out.println(courseJpaRepository.findById(2));
//		System.out.println(courseJpaRepository.findById(3));
	}

}	
