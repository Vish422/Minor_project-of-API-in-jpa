package org.db.miniproject1st.Entity;


import jakarta.persistence.*;

import javax.lang.model.type.UnionType;
import java.util.List;

@Entity
public class Leptop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String Brand;


    @OneToOne(cascade = CascadeType.ALL)

    @JoinColumn(name = "student_id",unique = true)
    private Student student;

    public Leptop(){}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBrand() {
        return Brand;
    }

    public void setBrand(String brand) {
        Brand = brand;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }
}
