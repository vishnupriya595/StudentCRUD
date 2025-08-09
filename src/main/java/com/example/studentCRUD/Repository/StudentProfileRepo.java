package com.example.studentCRUD.Repository;

import com.example.studentCRUD.Model.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentProfileRepo extends JpaRepository<StudentProfile,Long> {
}
