package org.db.miniproject1st.Controler;


import org.db.miniproject1st.Entity.Leptop;
import org.db.miniproject1st.Entity.Student;
import org.db.miniproject1st.Entity.Teacher;
import org.db.miniproject1st.Repo.LeptopRepo;
import org.db.miniproject1st.Repo.StudentRepo;
import org.db.miniproject1st.Repo.TeacherRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/students")
public class StudentControler{
private LeptopRepo leptopRepo;
private StudentRepo studentRepo;
private TeacherRepo teacherRepo;

    public StudentControler(LeptopRepo leptopRepo,StudentRepo studentRepo, TeacherRepo teacherRepo  ) {
        this.leptopRepo = leptopRepo;
        this.studentRepo = studentRepo;
        this.teacherRepo = teacherRepo;
    }

    @GetMapping
    public List<Leptop> findAll(@RequestBody Leptop leptop){
        return leptopRepo.findAll();
    }
    @PostMapping("/std")
    public Student addStudent(@RequestBody Student student) {

        return studentRepo.save(student);
    }

    @PostMapping("/lep")
    public Leptop addLep(@RequestBody Leptop leptop) {

        Student s = leptop.getStudent();  // single object

        s.setLeptop(leptop);

        return leptopRepo.save(leptop);
    }
    @PostMapping("/tec")
    public Teacher addTeacher(@RequestBody Teacher teacher){

        for (Student s:teacher.getStudent()){
            s.setTeacher(teacher);
        }
        return teacherRepo.save(teacher);
    }

    @PostMapping
    public Leptop save(@RequestBody Leptop leptop){
        return leptopRepo.save(leptop);
    }





}





