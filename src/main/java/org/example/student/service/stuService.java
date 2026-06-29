package org.example.student.service;

import org.example.student.Entity.studentEntity;
import org.example.student.Repo.studRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class stuService {
    @Autowired
    private studRepo studRepo;
    public studentEntity toStore(studentEntity s)
    {
        if(s.getAge()>0)
        {
            return studRepo.save(s);
        }
        return null;
    }
    public List<studentEntity> getAll()
    {
        return   studRepo.findAll();
    }
}
