package org.db.miniproject1st.Entity;


import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long student_id;
   private String Name;

    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL)
    private Leptop leptop;

    @ManyToOne
    @JoinColumn(name =" teacher_id")

    private Teacher teacher;

    public long getStudent_id() {
        return student_id;
    }

    public void setStudent_id(long student_id) {
        this.student_id = student_id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public Leptop getLeptop() {
        return leptop;
    }

    public void setLeptop(Leptop leptop) {
        this.leptop = leptop;
    }
    public Teacher getTeacher() {
        return teacher;
    }
    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }
}
