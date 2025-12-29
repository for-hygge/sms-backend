package org.example.smsbackend.service.Impl;

import lombok.AllArgsConstructor;
import org.example.smsbackend.dto.StudentDto;
import org.example.smsbackend.entity.Student;
import org.example.smsbackend.exception.ResourceNotFoundException;
import org.example.smsbackend.mapper.StudentMapper;
import org.example.smsbackend.repository.StudentRepository;
import org.example.smsbackend.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {

    private StudentRepository studentRepository;

    @Override
    public StudentDto createStudent(StudentDto studentDto) {
        Student student = StudentMapper.mapToStudent(studentDto);
        Student savedStudent = studentRepository.save(student);

        return StudentMapper.mapToStudentDto(savedStudent);
    }

    @Override
    public StudentDto getStudentById(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student does not exist with given id: " + studentId));
        return StudentMapper.mapToStudentDto(student);
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map((student) -> StudentMapper.mapToStudentDto(student))
                .collect(Collectors.toList());
    }

    @Override
    public StudentDto updateStudent(Long studentId, StudentDto updateStudentInfo) {
        Student student = studentRepository.findById(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student does not exist with given Id: " + studentId)
        );

        student.setFirstName(updateStudentInfo.getFirstName());
        student.setLastName(updateStudentInfo.getLastName());
        student.setEmail(updateStudentInfo.getEmail());

        Student updatedStudent = studentRepository.save(student);

        return StudentMapper.mapToStudentDto(updatedStudent);
    }

    @Override
    public void deleteStudent(Long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(
                () -> new ResourceNotFoundException("Student does not exist with given Id: " + studentId)
        );
        studentRepository.deleteById(studentId);
    }
}
