package techm.example.getmappingexample.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class TechmController {



    //Simple Example of Getmapping

    @GetMapping("/welcome")
    public String getMethodName() {
        return "ok.....";
    }
    






   
    


}
