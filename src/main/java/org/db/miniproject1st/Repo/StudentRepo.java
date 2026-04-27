package org.db.miniproject1st.Repo;

import org.db.miniproject1st.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Long> {


}
