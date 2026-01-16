package com.grpc.client.demo.grpcclientdemo.controller;

import com.grpc.client.demo.grpcclientdemo.client.PersonDetailsClient1;
import com.grpc.client.demo.grpcclientdemo.client.PersonDetailsClient2;
import com.proto.persondetails.PersonDetailsResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PersonDetailsController {

    @Autowired
    private PersonDetailsClient1 personDetailsClient1;

    @Autowired
    private PersonDetailsClient2 personDetailsClient2;

    @GetMapping("/get1/{id}")
    public String getPersonDetails1(@PathVariable("id") String id) {
        PersonDetailsResponse personDetails = personDetailsClient1.getPersonDetails(id);
        return personDetails.getFirstName() + " " + personDetails.getLastName();
    }

    @GetMapping("/get2/{id}")
    public String getPersonDetails2(@PathVariable("id") String id) {
        PersonDetailsResponse personDetails = personDetailsClient2.getPersonDetails(id);
        return personDetails.getFirstName() + " " + personDetails.getLastName();
    }

}
