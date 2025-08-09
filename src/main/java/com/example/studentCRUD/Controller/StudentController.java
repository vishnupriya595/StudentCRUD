package com.example.studentCRUD.Controller;

import com.example.studentCRUD.DTO.CourseInfoDTO;
import com.example.studentCRUD.DTO.studentRequestDTO;
import com.example.studentCRUD.DTO.studentResponseDTO;
import com.example.studentCRUD.Model.Student;
import com.example.studentCRUD.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public studentResponseDTO addStudent(@RequestBody studentRequestDTO studentRequestDTO) {
        return studentService.addStudent(studentRequestDTO); // ✅ FIXED
    }

    @PostMapping("/{studentId}/department/{departmentId}")
    public studentResponseDTO updateStudent(@PathVariable Long studentId, @PathVariable Long departmentId) {
        return studentService.assignDepartment(studentId, departmentId);
    }

    @PostMapping("/{studentId}/course/")
    public studentResponseDTO updateCourse(@PathVariable Long studentId, @RequestBody CourseInfoDTO courseInfoDTO) {
        return studentService.assignCourse(studentId, courseInfoDTO); // ✅ FIXED
    }

    @DeleteMapping("/delete/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentService.removeStudent(id);
    }
}
