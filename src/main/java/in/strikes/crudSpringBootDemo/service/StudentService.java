package in.strikes.crudSpringBootDemo.service;

import in.strikes.crudSpringBootDemo.entity.Student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq){
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    public Student getStudent(Long id){
        Optional<Student> studentRes = studentRepository.findById(id);
//        return studentRes.orElse(null);

        if(studentRes.isEmpty()){
            return null;
        }

        return studentRes.get();
    }

    public List<Student> getAllStudent(){
        List<Student> studentList = studentRepository.findAll();
        return studentList;
    }

    public Student updateStudent(Long id, Student studentReq){
        Optional<Student> existingStudent = studentRepository.findById(id);

        if(existingStudent.isEmpty()){
            return null;
        }

        Student studentResp = existingStudent.get();

        studentResp.setAge(studentReq.getAge());
        studentResp.setEmail(studentReq.getEmail());
        studentResp.setName(studentReq.getName());
        studentResp.setRollNo(studentReq.getRollNo());
        studentResp.setSubject(studentReq.getSubject());

        return studentRepository.save(studentResp);
    }

    public Boolean deleteStudent(Long id){
        if(!studentRepository.existsById(id)){
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }
}
