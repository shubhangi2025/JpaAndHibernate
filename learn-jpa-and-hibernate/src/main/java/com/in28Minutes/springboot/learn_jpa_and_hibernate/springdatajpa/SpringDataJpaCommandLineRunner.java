package com.in28Minutes.springboot.learn_jpa_and_hibernate.springdatajpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.in28Minutes.springboot.learn_jpa_and_hibernate.course.Course;

@Component
public class SpringDataJpaCommandLineRunner implements CommandLineRunner{

	@Autowired
	private SpringDataJpaRepository springDataJpaRepository;
	
	@Override
	public void run(String... args) throws Exception {
		springDataJpaRepository.save(new Course(1,"Azure jpa", "in28Minutes"));
		springDataJpaRepository.save(new Course(2,"AWS jpa", "in28Minutes"));
		springDataJpaRepository.save(new Course(3,"Springboot jpa", "in28Minutes"));
		
		springDataJpaRepository.deleteById(1l);
		
		System.out.println(springDataJpaRepository.findById(2l));
		System.out.println(springDataJpaRepository.findById(3l));
		
		System.out.println(springDataJpaRepository.findAll());
		System.out.println("Course count:"+ springDataJpaRepository.count());
		
		System.out.println("List by Author:");
		System.out.println(springDataJpaRepository.findByAuthor("in28Minutes"));
		
		System.out.println("List by Course name:");
		System.out.println(springDataJpaRepository.findByName("AWS jpa"));
		
		
	}

}	
