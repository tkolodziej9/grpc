package com.grpc.client.demo.grpcclientdemo.client;

import com.proto.persondetails.GetPersonDetailsRequest;
import com.proto.persondetails.PersonDetailsResponse;
import com.proto.persondetails.PersonDetailsServiceGrpc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PersonDetailsClient2 {

    @Autowired
    private PersonDetailsServiceGrpc.PersonDetailsServiceBlockingStub blockingStub;

    public PersonDetailsResponse getPersonDetails(String id) {
        return blockingStub.getPersonDetails(GetPersonDetailsRequest.newBuilder().setId(id).build());
    }

}
