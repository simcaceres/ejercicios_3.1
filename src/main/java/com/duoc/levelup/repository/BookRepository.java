package com.duoc.levelup.repository;


import com.duoc.levelup.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

}
