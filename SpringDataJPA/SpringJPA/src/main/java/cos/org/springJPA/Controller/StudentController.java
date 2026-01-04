package cos.org.springJPA.Controller;

import cos.org.springJPA.Entity.Student;
import cos.org.springJPA.Repository.StudentRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentRepo studentRepo;
//to inject dependency no need to use @Autowired for a class which have only one variable.
    public StudentController(StudentRepo studentRepo){
        this.studentRepo = studentRepo;
    }

    @PostMapping
    public Student createStudent(@RequestBody Student student){
        return studentRepo.save(student);
    }

    @GetMapping
    public List<Student> getAllStudent(){
        return studentRepo.findAll();
    }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable long id, @RequestBody Student student){
        Student s = studentRepo.findById(id).orElseThrow(()->new RuntimeException("Student Not Found"));
        s.setName(student.getName());
        s.setEmail(student.getEmail());
        return studentRepo.save(s);
    }
    @PatchMapping("/{id}")
    public Student patchStudent(@PathVariable long id,@RequestBody Student student){
        Student s = studentRepo.findById(id).orElseThrow(()->new RuntimeException("Student Not Found"));
        s.setName(student.getName());
        return studentRepo.save(s);
    }
}
