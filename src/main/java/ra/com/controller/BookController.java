package ra.com.controller;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ra.com.dto.BookDto;
import ra.com.dto.BookDtoUpdate;
import ra.com.model.Books;
import ra.com.service.BooksService;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BooksService booksService;

    @GetMapping("/findall")
    public String findAll(Model model){
        List<Books> listBook = booksService.findAllBooks();
        model.addAttribute("listBook" , listBook);
        return "bookManage";
    }


    @GetMapping("/addBook")
    public String showFormAdd(Model model){
        BookDto bookDto = new BookDto();
        model.addAttribute("bookDto", bookDto);
        return "addBook";
    }

    @PostMapping("/addBook")
    public String addBook(@Valid @ModelAttribute("bookDto") BookDto bookDto, BindingResult bindingResult,Model model){
        if(bindingResult.hasErrors()){
            return "addBook";
        }
        boolean result = booksService.addBooks(bookDto);
        if (result) {
            return "redirect:/books/findall";
        }else {
            return "error";
        }
    }

    @GetMapping("/update")
    public String showFormUpdate(Model model, @RequestParam("id") long id){
        BookDtoUpdate bookDtoUpdate = booksService.findBookDtobyId(id);
        model.addAttribute("bookDtoUpdate", bookDtoUpdate);
        return "updateBook";
    }

    @PostMapping("/update")
    public String updatebooks(@Valid @ModelAttribute("bookDtoUpdate") BookDtoUpdate bookDtoUpdate, BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            return "updateBook";
        }
        boolean result = booksService.updateBooks(bookDtoUpdate);
        if(result){
            return "redirect:/books/findall";
        }
        else {
            return "error";
        }
    }

    @GetMapping("/delete")
    public String deleteBooks(@RequestParam("id") long id){
        boolean result = booksService.deleteBooks(id);
        if(result){
            return "redirect:/books/findall";
        }else {
            return "error";
        }
    }

}
