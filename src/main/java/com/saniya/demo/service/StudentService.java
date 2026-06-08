package com.saniya.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.saniya.demo.model.Student;
import com.saniya.demo.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;
 //add student
    public Student addStudent(Student s) {
        return repo.save(s);
    }
  //get all students
    public List<Student> getAllStudents() {
        return repo.findAll();
    }
  //delete student by id
    public Student deleteStudent(int id) {
        Student student = repo.findById(id).orElse(null);
        if (student != null) {
            repo.deleteById(id);
        }
        return student;
    }
    //update student
    public Student updateStudent(Student s) {
        Student existingStudent = repo.findById(s.getId()).orElse(null);
        if (existingStudent != null) {
            existingStudent.setAge(s.getAge());
            existingStudent.setName(s.getName());
            existingStudent.setMarks(s.getMarks());
            existingStudent.setGrade(s.getGrade());
            existingStudent.setAttendance(s.getAttendance());
            existingStudent.setCourse(s.getCourse());
            return repo.save(existingStudent);
        }
        return s;
    }
}
