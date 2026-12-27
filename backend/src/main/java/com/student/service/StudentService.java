package com.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.entity.Student;
import com.student.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Add Student
    public Student addStudent(Student student) {
        student.setStatus(1);
        return studentRepository.save(student);
    }

    // View Active Students
    public List<Student> getAllStudents() {
        return studentRepository.findByStatus(1);
    }

    // Search Active Student
    public Optional<Student> getStudentById(int id) {
        return studentRepository.findByIdAndStatus(id, 1);
    }

    // Update Active Student
    public Student updateStudent(int id, Student student) {

        Optional<Student> existingStudent =
                studentRepository.findByIdAndStatus(id, 1);

        if (existingStudent.isPresent()) {

            Student s = existingStudent.get();

            s.setName(student.getName());
            s.setAge(student.getAge());
            s.setGender(student.getGender());
            s.setCourse(student.getCourse());
            s.setEmail(student.getEmail());
            s.setPhone(student.getPhone());
            s.setMarks(student.getMarks());

            return studentRepository.save(s);
        }

        return null;
    }

    // Soft Delete Student
    public boolean deleteStudent(int id) {

        Optional<Student> existingStudent =
                studentRepository.findByIdAndStatus(id, 1);

        if (existingStudent.isPresent()) {

            Student s = existingStudent.get();

            s.setStatus(0);

            studentRepository.save(s);

            return true;
        }

        return false;
    }
    public long getTotalStudents() {
        return studentRepository.count();
    }

    public long getActiveStudents() {
        return studentRepository.countByStatus(1);
    }

    public long getDeletedStudents() {
        return studentRepository.countByStatus(0);
    }
}