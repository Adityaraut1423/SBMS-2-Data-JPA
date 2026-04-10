package com.aadiandjava.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aadiandjava.entity.Employee;
import java.util.List;



//@Repository -> It is optional
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	
//	List<Employee> findByDep(String dep,String gender);
	
//	List<Employee> findByDepGender(String dep,String gender);
	
//  List<Employee> findBySalaryGreaterThan(Double salary);	

//	List<Employee> findBySalaryLessThan(Double salary);	
	
//	List<Employee> findByGenderAndSalaryGreaterThan(String gender,Double salary);	

//	List<Employee> findByNameStartingWith(String firstChar);
	
//	List<Employee> findByNameEndingWith(String lastChar);
	
//	List<Employee> findByNameStartingWithAndSalaryGreaterThan(String firstChar,double salary);
	
//	List<Employee> findByNameStartingWithOrCityStartingWithOrGender(String firstChar,String city,String gender);
	
//	List<Employee> findByNameContaining(String str);
	
	
	
	
	
}
