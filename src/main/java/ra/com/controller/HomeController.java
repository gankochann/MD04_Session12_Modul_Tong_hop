package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.com.model.Books;
import ra.com.service.BooksService;

import java.util.List;

@Controller
@RequestMapping("/home")
public class HomeController {
    @Autowired
    private BooksService booksService;

    @RequestMapping("/findall")
    public String findAllBookItems(Model model){
        List<Books> booksList = booksService.findAllBooks();
        model.addAttribute("booksList",booksList);
        return "home";
    }
}
