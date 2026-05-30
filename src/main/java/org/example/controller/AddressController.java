package org.example.controller;

import org.example.entity.Address;
import org.example.entity.Student;
import org.example.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/address")
    public class AddressController {

        @Autowired
        private AddressService addressService;

        @PostMapping
        public Address saveAddress(@RequestBody Address address) {

            return addressService.saveAddress(address);
        }

        @GetMapping("/city/{name}")
        public String getCity(@PathVariable String name) {

            return addressService.getCityByStudentName(name);
        }
    }