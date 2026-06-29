package org.example.student.Entity;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@JsonPropertyOrder({"roll", "name", "age", "address"})
public class studentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int roll;
    String name;
    int age;
    String address;

    public int getRoll() {
        return roll;
    }

    public void setRoll(int rollno) {
        this.roll = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
