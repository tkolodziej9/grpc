package com.grpc.client.demo.grpcclientdemo.configuration;

import com.grpc.client.demo.grpcclientdemo.interceptor.PersonDetailsInterceptor;
import com.proto.persondetails.PersonDetailsServiceGrpc;
import io.grpc.ClientInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.grpc.client.GlobalClientInterceptor;
import org.springframework.grpc.client.GrpcChannelFactory;

@Configuration
public class GrpcConfiguration {

    @Bean
    public PersonDetailsServiceGrpc.PersonDetailsServiceBlockingStub personDetailsClient(GrpcChannelFactory grpcChannelFactory) {
        return PersonDetailsServiceGrpc.newBlockingStub(grpcChannelFactory.createChannel("local"));
    }

    @Bean
    @Order(100)
    @GlobalClientInterceptor
    public ClientInterceptor personDetailsInterceptor() {
        return new PersonDetailsInterceptor();
    }

}
