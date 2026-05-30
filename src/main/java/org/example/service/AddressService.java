package org.example.service;

import java.util.*;
import org.example.entity.Address;
import org.example.entity.Student;
import org.example.repository.AddressRepository;
import org.example.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private StudentRepository repository;

    public Address saveAddress(Address address){
        return addressRepository.save(address);
    }

    public String getCityByStudentName(String name) {

        Student student = repository.findStudentByName(name);

        if(student == null) {
            return "Student not found";
        }

        if(student.getAddress() == null) {
            return "Address not found";
        }

        return student.getAddress().getCity();
    }
}
