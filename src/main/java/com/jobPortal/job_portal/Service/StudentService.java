package com.jobPortal.job_portal.Service;

import com.jobPortal.job_portal.DTO.StudentDTO;
import com.jobPortal.job_portal.Entity.Student;
import com.jobPortal.job_portal.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;


    public StudentDTO getStudentByEmail(String email) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found with email: " + email));
        return mapToDTO(student);
    }


    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        return mapToDTO(student);
    }


    public StudentDTO createOrUpdateStudent(StudentDTO dto) {
        Optional<Student> existing = studentRepository.findByEmail(dto.email);
        Student student = existing.orElse(new Student());

        student.setName(dto.name);
        student.setEmail(dto.email);
        student.setPhone(dto.phone);
        student.setQualifiaction(dto.qualifiaction);
        student.setResumeURL(dto.resumeURL);

        Student saved = studentRepository.save(student);
        return mapToDTO(saved);
    }


    private StudentDTO mapToDTO(Student student) {
        return new StudentDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getPhone(),
                student.getQualifiaction(),
                student.getResumeURL()
        );
    }
}
