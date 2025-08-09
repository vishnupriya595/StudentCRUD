package com.example.studentCRUD.Service;

import com.example.studentCRUD.DTO.CourseInfoDTO;
import com.example.studentCRUD.DTO.studentRequestDTO;
import com.example.studentCRUD.DTO.studentResponseDTO;
import com.example.studentCRUD.Mapper.MapperStudentDTO;
import com.example.studentCRUD.Model.Course;
import com.example.studentCRUD.Model.Department;
import com.example.studentCRUD.Model.Student;
import com.example.studentCRUD.Repository.CourseRepo;
import com.example.studentCRUD.Repository.DepartmentRepo;
import com.example.studentCRUD.Repository.StudentProfileRepo;
import com.example.studentCRUD.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service

public class StudentService {
    @Autowired
    StudentRepo studentRepo;
    @Autowired
    CourseRepo courseRepo;
    @Autowired
    StudentProfileRepo studentProfileRepo;
    @Autowired
    DepartmentRepo departmentRepo;
    @Autowired
    MapperStudentDTO mapperStudentDTO;

    public studentResponseDTO addStudent(studentRequestDTO studentRequestDTO) {
        Student student = mapperStudentDTO.toEntity(studentRequestDTO);
        studentRepo.save(student);
        return mapperStudentDTO.toResponseDTO(student);
    }

    public studentResponseDTO assignDepartment(long studentId, long departmentId) {
        Department department = departmentRepo.findById(departmentId).orElseThrow();
        Student  student = studentRepo.findById(studentId).orElseThrow();
        student.setDepartment(department);
        studentRepo.save(student);
        return mapperStudentDTO.toResponseDTO(student);
    }

    public studentResponseDTO assignCourse(long studentId, CourseInfoDTO courseEnroll) {
        Student student = studentRepo.findById(studentId).orElseThrow();
        Set<Course> courses = new HashSet<>(courseRepo.findAllById(courseEnroll.getCourseIds()));
        student.getCourses().addAll(courses);
        studentRepo.save(student);
        return mapperStudentDTO.toResponseDTO(student);
    }

    public String removeStudent(long studentId) {
        studentRepo.deleteById(studentId);
        return "Success";
    }
}
