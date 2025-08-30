package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.dto.BookDto;
import ra.com.dto.BookDtoUpdate;
import ra.com.model.Books;
import ra.com.repositori.ipm.BooksRepoIpm;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class BooksService {
    @Autowired
    private BooksRepoIpm booksRepoIpm;

    @Autowired
    private UploadService uploadService;

    public List<Books> findAllBooks(){
        return booksRepoIpm.findAllBooks();
    }
    @Transactional
    public boolean addBooks(BookDto bookDto){
        String imageUrl = uploadService.upload(bookDto.getImage());
        //chuyen tu dto ve entity
        Books book = new Books(
                bookDto.getId(),
                bookDto.getTitle(),
                bookDto.getAuthor(),
                bookDto.getPrice(),
                bookDto.getPublishYear(),
                imageUrl
        );
        return booksRepoIpm.save(book);
    }
    @Transactional
    public boolean updateBooks(BookDtoUpdate bookDtoUpdate){
        String imageUrlUpdate;
       if(bookDtoUpdate.getImage()!= null && !bookDtoUpdate.getImage().getOriginalFilename().isEmpty()){
           imageUrlUpdate = uploadService.upload(bookDtoUpdate.getImage());
       }else {
           imageUrlUpdate = bookDtoUpdate.getOldUrl();
       }
       Books book = new Books(
               bookDtoUpdate.getId(),
               bookDtoUpdate.getTitle(),
               bookDtoUpdate.getAuthor(),
               bookDtoUpdate.getPrice(),
               bookDtoUpdate.getPublishYear(),
               imageUrlUpdate
       );
        return booksRepoIpm.update(book);
    }
    @Transactional
    public  boolean deleteBooks(long id){
        return booksRepoIpm.delete(id);
    }

    public BookDtoUpdate findBookDtobyId(long id){
        Books book = booksRepoIpm.findBookById(id);
        BookDtoUpdate bookDtoUpdate = new BookDtoUpdate(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getPublishYear(),
                book.getImage(),
                null
        );
        return bookDtoUpdate;
    }

}
