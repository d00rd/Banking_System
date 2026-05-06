package gRPC;

import io.grpc.stub.StreamObserver;


public class BankServiceImpl extends BankServiceGrpc.BankServiceImplBase {


    @Override
    public void add(AmountRequest req, StreamObserver<Empty> responseObserver) {
        Account acc = Account.getAccount(req.getId());

        if (acc == null) {
            responseObserver.onError(new RuntimeException("Account not found"));
            return;
        }

        acc.add(req.getAmount());

        responseObserver.onNext(Empty.newBuilder().build());
        responseObserver.onCompleted();
    }

    @Override
    public void withdraw(AmountRequest req, StreamObserver<Empty> responseObserver) {
        Account acc = Account.getAccount(req.getId());

        if (acc == null) {
            responseObserver.onError(new RuntimeException("Account not found"));
            return;
        }

        try {
            acc.withdraw(req.getAmount());
            responseObserver.onNext(Empty.newBuilder().build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    @Override
    public void transfer(TransferRequest req, StreamObserver<Empty> responseObserver) {
        Account from = Account.getAccount(req.getFromId());
        Account to = Account.getAccount(req.getToId());

        if (from == null || to == null) {
            responseObserver.onError(new RuntimeException("Account not found"));
            return;
        }

        try {
            from.transfer(to, req.getAmount());
            responseObserver.onNext(Empty.newBuilder().build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(e);
        }
    }

    @Override
    public void query(QueryRequest req, StreamObserver<BalanceResponse> responseObserver) {
        Account acc = Account.getAccount(req.getId());

        if (acc == null) {
            responseObserver.onError(new RuntimeException("Account not found"));
            return;
        }

        BalanceResponse response = BalanceResponse.newBuilder()
                .setBalance(acc.query())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}