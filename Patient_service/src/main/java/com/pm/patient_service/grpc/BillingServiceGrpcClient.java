package com.pm.patient_service.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class BillingServiceGrpcClient {
    private static final Logger log = LoggerFactory.getLogger(BillingServiceGrpcClient.class);
    private final billing.BillingServiceGrpc.BillingServiceBlockingStub blockingStub;
    // eto khon to grpc k call korar jnno local host use kora  hocchilo but production e
    // nischoi hbe na and the ip and port number will bey dynamic seta k handle korar jnno ekta function
    public  BillingServiceGrpcClient(
            @Value("${billing.service.address:localhost}") String ip,
            @Value("${billing.service.grpc.port:9001}") int port
    ){
        //
        ManagedChannel channel = ManagedChannelBuilder.forAddress(ip, port).usePlaintext().build();
        log.info("billing service grpc client ${}",ip);
        log.info("billing service grpc port ${}",port);
        blockingStub = billing.BillingServiceGrpc.newBlockingStub(channel);
    }
    public BillingResponse CreateBillingAccount(String PatientId, String name , String email){
        BillingRequest request = BillingRequest.newBuilder().setName(name).setEmail(email).setPatientId(PatientId).build();

        BillingResponse response = blockingStub.createBillingAccount(request);
        return response;
    }
}
