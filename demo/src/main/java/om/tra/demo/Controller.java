package om.tra.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

@RestController
public class Controller {
    @GetMapping("greet")
    public String greeting(@RequestParam String name){
        return "Hi " +name +" :> ";
    }
    @GetMapping("book")
    public List<Book> books(){
        return Arrays.asList(
                new Book("Muneera","234rr","Zero to hero"),
                new Book("Saif","234rr","Java programming"),
                new Book("Muna","34rl","Atomic Habit"),
                new Book("Ali ","234rs","purbule cow"),
                new Book("Muhammed","234rn","Zero to hero")
        );
    }


}
