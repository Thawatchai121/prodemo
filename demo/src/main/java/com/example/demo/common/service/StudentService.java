package com.example.demo.common.service;
import com.example.demo.common.dto.StudentReq;
import com.example.demo.common.dto.StudentRes;
import com.example.demo.common.entity.StudentEntity;
import com.example.demo.common.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void saveStudent(StudentReq studentReq) {
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setName(studentReq.getName());
        studentEntity.setAge(studentReq.getAge());
        studentEntity.setPoint(studentReq.getPoint());
        studentEntity.setAddress(studentReq.getAddress());
        studentRepository.save(studentEntity);

    }

    public List<StudentRes> findAll() {
        List<StudentRes> studentResList = new ArrayList<>();
        List<StudentEntity> studentEntitys = (List<StudentEntity>) studentRepository.findAll();
        for(int i = 0; i < studentEntitys.size();i++) {
            StudentRes studentRes = new StudentRes();
            studentRes.setId(studentEntitys.get(i).getId());
            studentRes.setName(studentEntitys.get(i).getName());
            studentRes.setAge(studentEntitys.get(i).getAge());
            studentRes.setPoint(studentEntitys.get(i).getPoint());
            studentRes.setAddress(studentEntitys.get(i).getAddress());
            studentResList.add(studentRes);
        }
        return studentResList;
    }
    public StudentRes findById(Long id) {

        StudentEntity entity = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found id = " + id));

        StudentRes res = new StudentRes();
        res.setId(entity.getId());
        res.setName(entity.getName());
        res.setAge(entity.getAge());
        res.setPoint(entity.getPoint());
        res.setAddress(entity.getAddress());
        return res;
    }

}