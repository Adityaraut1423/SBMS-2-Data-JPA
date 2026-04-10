
package com.aadiandjava.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table (name = "Books")
//@Getter
//@Setter
//@AllArgsConstructor
//@NoArgsConstructor
@Data //Combination of all annotations
@AllArgsConstructor
@NoArgsConstructor
public class Book {
	

	@Id
	private int id;
	
	private String name;
	
	private double price;
	
	private int qty;
	
	
	

}
