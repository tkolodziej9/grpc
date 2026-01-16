package com.grpc.client.demo.grpcclientdemo.interceptor;

import io.grpc.*;

public class PersonDetailsInterceptor implements ClientInterceptor {

    @Override
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
        System.out.println("INTERCEPTOR: " + this.getClass().getName() + ":" + method.getServiceName() + ":" + method.getBareMethodName());
        return next.newCall(method, callOptions);
    }

}
