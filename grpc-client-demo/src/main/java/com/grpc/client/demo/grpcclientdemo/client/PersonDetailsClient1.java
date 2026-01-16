package com.grpc.client.demo.grpcclientdemo.client;

import com.proto.persondetails.GetPersonDetailsRequest;
import com.proto.persondetails.PersonDetailsResponse;
import com.proto.persondetails.PersonDetailsServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.springframework.stereotype.Component;

@Component
public class PersonDetailsClient1 {

    private final PersonDetailsServiceGrpc.PersonDetailsServiceBlockingStub blockingStub;

    public PersonDetailsClient1() {
        ManagedChannel managedChannel = ManagedChannelBuilder.forAddress("localhost", 9090)
                .usePlaintext()
                .build();
        this.blockingStub = PersonDetailsServiceGrpc.newBlockingStub(managedChannel);
    }

    public PersonDetailsResponse getPersonDetails(String id) {
        return blockingStub.getPersonDetails(GetPersonDetailsRequest.newBuilder().setId(id).build());
    }

}
