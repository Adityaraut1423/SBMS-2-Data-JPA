package com.aadiandjava.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.aadiandjava.entity.Book;

@Repository
public interface BookRepository extends CrudRepository<Book,Integer>{
                                        //JPARepository
}
