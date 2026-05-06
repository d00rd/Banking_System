package gRPC;

import gRPC.Account;
import io.grpc.Server;
import io.grpc.ServerBuilder;

public class BankServer {

    public static void main(String[] args) throws Exception {
        Server server = ServerBuilder.forPort(50051)
                .addService(new BankServiceImpl())
                .build();

        new Account(1, "Bob", 3000);
        new Account(2, "Ana", 5000);
        new Account(3, "Alin", 50);
        new Account(4, "Bob", 100);

        server.start();
        System.out.println("gRPC Server running on port 50051");

        server.awaitTermination();
    }
}