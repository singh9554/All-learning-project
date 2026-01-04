package cos.org.SpringSecurity.Controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bal")
public class BankController {

    @GetMapping
    public int getBalance(){
        return 10000;
    }

    @PostMapping("/add")
    public int updateBalance(@RequestParam String account, @RequestParam int balance){

        return balance;
    }
}
