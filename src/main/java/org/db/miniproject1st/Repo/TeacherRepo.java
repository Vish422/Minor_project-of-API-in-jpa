package org.db.miniproject1st.Repo;

import org.db.miniproject1st.Entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepo extends JpaRepository<Teacher, Integer> {

}
