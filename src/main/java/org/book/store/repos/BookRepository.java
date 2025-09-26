package org.book.store.repos;

import org.book.store.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer>{

    @Query(
            value = "SELECT author_name FROM author WHERE author_id = " +
                    "(SELECT author_id FROM book WHERE id = :bookId)",
            nativeQuery = true
    )
    String getAuthorNameByBookId(@Param("bookId") int bookId);
}
