package com.aadiandjava;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.aadiandjava.entity.Book;
import com.aadiandjava.entity.Employee;
import com.aadiandjava.repository.BookRepository;
import com.aadiandjava.repository.EmployeeRepository;
@SpringBootApplication
public abstract class Sbms2DataJpaApplication implements CommandLineRunner {

    private final BookRepository bookRepository;

    Sbms2DataJpaApplication(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

	public static void main(String[] args) {
		SpringApplication.run(Sbms2DataJpaApplication.class, args);
	}
	
	@Autowired
	EmployeeRepository employeeRepository;

	@Override
	public void run(String... args) throws Exception {
		
	
//	employeeRepository.findByDep("IT").forEach(i->System.err.println(i));
		
//  employeeRepository.findByDepAndGender("HR","Female").forEach(i->System.err.println(i));
		
//  employeeRepository.findBySalaryGreaterThan(47000.00).forEach(i->System.err.println(i));
		
//  employeeRepository.findBySalaryLessThan(28000.00).forEach(i->System.err.println(i));	
		
//	employeeRepository.findByGenderAndSalaryGreaterThan("Female",40000.00).forEach(i->System.err.println(i));
		
//	employeeRepository.findByNameStartingWith("N").forEach(i->System.err.println(i));
		
//	employeeRepository.findByNameEndingWith("t").forEach(i->System.err.println(i));
		
//	employeeRepository.findByNameStartingWithAndSalaryGreaterThan("A", 29000.00).forEach(i->System.err.println(i));
		
//	employeeRepository.findByNameStartingWithOrCityStartingWithOrGender("A", "D", "Male").forEach(i->System.err.println(i));
		
//	employeeRepository.findByNameContaining("g").forEach(i->System.err.println(i));
		
		
		
		
		
		
		
		
	//Filltering
		
//		Employee e = new Employee();
//		e.setGender("Female");	 //1st Filter  Kiti pn Filter lau shakto
//		e.setDep("IT");
//		e.setCity("Pune");
//		e.setSalary(8000.00);
//	    Example<Employee> of = Example.of(e);
//	    List<Employee> employees = employeeRepository.findAll(of);
//	    
//	    employees.forEach(i->System.err.println(i));
//		
		
//-----------------------------------------------------------------------------	
		
	// Sorting	
		
//	Sort sort = Sort.by("name").descending();	//Sort By name,salary,city,etc.  Sort sort = Sort.by("name");
//	                                //ByDefault Sorted By accending
//	List<Employee> employees = employeeRepository.findAll(sort);
//	
//	employees.forEach(i->System.err.println(i));
	
//------------------------------------------------------------------------------		
		
	// Paging
		
//		int pageNo=1; //PageNo , PageSize
//		
//		PageRequest of = PageRequest.of(pageNo-1,6);
//		Page<Employee> page = employeeRepository.findAll(of);
//		List<Employee> employees = page.getContent();
//		
//		
//		 
//		for(Employee emp:employees)
//		{
//			System.err.println(emp);
//		}
		
//---------------------------------------------------------------------------------		
		
		
		
		
		
		
		
		
	}
}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		 List<Employee> employees = Arrays.asList(
//
//		            new Employee("Aditya","Daryapur","IT","Male",29999.00),
//		            new Employee("Rohit","Amravati","HR","Male",28000.00),
//		            new Employee("Sneha","Nagpur","Finance","Female",35000.00),
//		            new Employee("Pooja","Pune","Marketing","Female",32000.00),
//		            new Employee("Amit","Mumbai","IT","Male",45000.00),
//		            new Employee("Kiran","Nashik","Sales","Male",27000.00),
//		            new Employee("Neha","Aurangabad","HR","Female",30000.00),
//		            new Employee("Saurabh","Solapur","Finance","Male",38000.00),
//		            new Employee("Komal","Satara","IT","Female",42000.00),
//		            new Employee("Rahul","Kolhapur","Marketing","Male",31000.00),
//
//		            new Employee("Anjali","Jalgaon","HR","Female",29000.00),
//		            new Employee("Vikas","Akola","Sales","Male",26000.00),
//		            new Employee("Riya","Wardha","IT","Female",41000.00),
//		            new Employee("Sanjay","Bhandara","Finance","Male",39000.00),
//		            new Employee("Priya","Chandrapur","Marketing","Female",33000.00),
//		            new Employee("Nikhil","Gondia","IT","Male",44000.00),
//		            new Employee("Shruti","Yavatmal","HR","Female",31000.00),
//		            new Employee("Manish","Washim","Sales","Male",28000.00),
//		            new Employee("Kavita","Parbhani","Finance","Female",36000.00),
//		            new Employee("Deepak","Latur","IT","Male",47000.00),
//
//		            new Employee("Sonal","Beed","Marketing","Female",34000.00),
//		            new Employee("Rakesh","Osmanabad","Sales","Male",29500.00),
//		            new Employee("Pankaj","Nanded","IT","Male",43000.00),
//		            new Employee("Aishwarya","Hingoli","HR","Female",30500.00),
//		            new Employee("Mohit","Dhule","Finance","Male",37500.00),
//		            new Employee("Bhavana","Malegaon","Marketing","Female",32500.00),
//		            new Employee("Yogesh","Buldhana","Sales","Male",28500.00),
//		            new Employee("Shubham","Khamgaon","IT","Male",45500.00),
//		            new Employee("Megha","Pandharpur","HR","Female",31500.00),
//		            new Employee("Nitin","Baramati","Finance","Male",39500.00),
//
//		            new Employee("Pallavi","Indapur","Marketing","Female",33500.00),
//		            new Employee("Ajay","Shrirampur","Sales","Male",29000.00),
//		            new Employee("Tanvi","Sangli","IT","Female",42500.00),
//		            new Employee("Prasad","Miraj","Finance","Male",40500.00),
//		            new Employee("Swati","Ichalkaranji","HR","Female",31000.00),
//		            new Employee("Rohini","Ratnagiri","Marketing","Female",34500.00),
//		            new Employee("Sunil","Sindhudurg","Sales","Male",27500.00),
//		            new Employee("Harshad","Panvel","IT","Male",48000.00),
//		            new Employee("Vaishali","Alibag","HR","Female",30000.00),
//		            new Employee("Sameer","Thane","Finance","Male",41500.00)
//		        );
//
//		        employeeRepository.saveAll(employees);
//		        System.out.println("✅ 50 Employees inserted successfully");
//				
//		
//		
//		
//	}	
//}
//
//	
//	
//	
//	
//	
//	
//	
//	
	
	
//========================================================================================================================	
	
	
	
	
	
	
	

	
//	@Autowired
//	BookRepository bookRepository;
//	
//	@Override    //alt + shift + s
//	public void run(String... args) throws Exception { // call automatically when application start
//		
//		Book b1 = new Book(3,"JavaScript",8000,7);
//		Book b2 = new Book(4,"Spring",9000,8);
//		Book b3 = new Book(5,"Angular",10000,9);
		
//      bookRepository.save(b);
		
//		bookRepository.saveAll(Arrays.asList(b1,b2,b3));
		
//    	Book b1 = new Book(3,"JS",8000,7); 
     	
//    	bookRepository.save(b1);   //same for update but id is same as old
     	                           // insert + update same 
     	
     	
//    Iterable<Book> books = bookRepository.findAll(); 	// Alt+Shift+L to find return type	
                                                        // Show All On Console
		
       // books.forEach(b->System.err.println(b));   Java 8 Features
             
                 // OR
        
//        for(Book b:books)
//        {
//        	System.err.println(b);
//        }
//		
        
                // OR
        
//        Iterator<Book> iterator = books.iterator();
//        
//        while(iterator.hasNext())
//        {
//        	System.err.println(iterator.next());
//        }
//              
        
       
        
//        Optional<Book> byId = bookRepository.findById(22);
//        
//        if(byId.isPresent())
//        {
//        	System.err.println(byId.get());
//        }
//        else
//        {
//        	System.err.println("Not Found");
//        }
		
//		bookRepository.findAllById(Arrays.asList(1,2,3)).forEach(b->System.err.println(b));
		
//		boolean existsById = bookRepository.existsById(30);
//		System.err.println(existsById);
//        
		
//		long count = bookRepository.count();
//		System.err.println(count);
//        
//		if(bookRepository.existsById(5))
//		{
//			bookRepository.deleteById(5);
//		}
//		else
//		{
//			System.err.println("Not Found");
//		}
		
//		book
//		Repository.deleteAll();
	

