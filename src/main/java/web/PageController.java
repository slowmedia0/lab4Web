package web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping({"/", "/statistics"})
    public String statistics(){
        return "statistics";
    }

    @GetMapping("/main")
    public String main(){
        return "main";
    }
}