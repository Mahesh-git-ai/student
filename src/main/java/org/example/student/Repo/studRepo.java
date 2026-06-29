package org.example.student.Repo;

import org.example.student.Entity.studentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface studRepo extends JpaRepository<studentEntity,Integer> {
}
