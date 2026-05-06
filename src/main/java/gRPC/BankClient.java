package gRPC;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class BankClient {

    public static void main(String[] args) {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 50051)
                .usePlaintext()
                .build();

        BankServiceGrpc.BankServiceBlockingStub stub =
                BankServiceGrpc.newBlockingStub(channel);

        stub.add(AmountRequest.newBuilder().setId(1).setAmount(300).build());
        stub.withdraw(AmountRequest.newBuilder().setId(2).setAmount(10).build());
        stub.transfer(TransferRequest.newBuilder().setFromId(3).setToId(4).setAmount(50).build());

        System.out.println(stub.query(QueryRequest.newBuilder().setId(1).build()).getBalance());
        System.out.println(stub.query(QueryRequest.newBuilder().setId(2).build()).getBalance());
        System.out.println(stub.query(QueryRequest.newBuilder().setId(3).build()).getBalance());
        System.out.println(stub.query(QueryRequest.newBuilder().setId(4).build()).getBalance());

        channel.shutdown();
    }
}