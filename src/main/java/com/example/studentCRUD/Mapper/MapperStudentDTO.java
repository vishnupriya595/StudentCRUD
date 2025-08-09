package com.example.studentCRUD.Mapper;

import com.example.studentCRUD.DTO.CourseInfoDTO;
import com.example.studentCRUD.DTO.studentRequestDTO;
import com.example.studentCRUD.DTO.studentResponseDTO;
import com.example.studentCRUD.Model.Course;
import com.example.studentCRUD.Model.Student;
import com.example.studentCRUD.Model.StudentProfile;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component

public class MapperStudentDTO {

    public Student toEntity (studentRequestDTO dto) {
        Student student = new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setGender(dto.getGender());

        StudentProfile studentProfile = new StudentProfile();
        studentProfile.setAddress(dto.getAddress());
        studentProfile.setPhoneNumber(dto.getPhoneNumber());

        studentProfile.setStudent(student);
        student.setStudentProfile(studentProfile);
        return student;
    }

    public studentResponseDTO toResponseDTO (Student student) {

        if(student == null) {
            return null;
        }
        StudentProfile studentProfile = student.getStudentProfile();
        String department=(student.getDepartment()!=null)
                ? student.getDepartment().getDepartmentName()
                : null;

        List<String> courses =(student.getCourses()!=null)
                ?student.getCourses().stream().map(Course::getCourseName).toList()
                : null;

        List<String> courses1 =(student.getCourses()!=null)
                ?student.getCourses().stream().map(Course::getCourseCode).toList()
                : null;

        return new studentResponseDTO(
                (long)student.getId(),
                student.getName(),
                student.getEmail(),
                student.getGender(),
                department,
                courses,
                courses1,
                studentProfile!=null ? studentProfile.getAddress():null,
                studentProfile!=null ? studentProfile.getPhoneNumber():null

        );
    }


}

