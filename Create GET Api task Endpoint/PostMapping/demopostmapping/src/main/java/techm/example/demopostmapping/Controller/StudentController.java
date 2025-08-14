package techm.example.demopostmapping.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import techm.example.demopostmapping.Entity.Student;
import techm.example.demopostmapping.Repository.StudentRepository;


@RestController
public class StudentController {

    
    @Autowired
    private StudentRepository stdrepo;

    @PostMapping( 
        value="/path",
        consumes={"application/json","application/xml"},
        produces={"application/json","application/xml"}        
        )

    public Student postMethodName(@RequestBody Student std) {
        System.out.println("id:-"+std.getSid());
        System.out.println("name:-"+std.getSname());
        System.out.println("add:-"+std.getSadd());

        //  stdrepo.save(std);
        
        return std;
    }
    
    
}
