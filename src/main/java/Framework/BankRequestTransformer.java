package Framework;

import RequestReply.ByteStreamTransformer;

import java.nio.charset.StandardCharsets;


public class BankRequestTransformer implements ByteStreamTransformer {

    private final BankService bankService;

    public BankRequestTransformer(BankService bankService) {
        this.bankService = bankService;
    }

    @Override
    public byte[] transform(byte[] input) {
        String request = new String(input, StandardCharsets.UTF_8);
        System.out.println("Server received request: " + request);

        try {
            String response = handle(request);
            return response.getBytes(StandardCharsets.UTF_8);

        } catch (Exception e) {
            String error = "ERROR," + e.getMessage();
            return error.getBytes(StandardCharsets.UTF_8);
        }
    }

    private String handle(String request) throws Exception {
        String[] parts = request.split(",");

        if (parts.length == 0 || parts[0].isBlank()) {
            throw new Exception("Empty request");
        }

        String method = parts[0];

        switch (method) {
            case "add": {
                requireArgumentCount(parts, 3);
                int id = Integer.parseInt(parts[1]);
                float amount = Float.parseFloat(parts[2]);

                bankService.add(id, amount);
                return "OK";
            }

            case "withdraw": {
                requireArgumentCount(parts, 3);
                int id = Integer.parseInt(parts[1]);
                float amount = Float.parseFloat(parts[2]);

                bankService.withdraw(id, amount);
                return "OK";
            }

            case "transfer": {
                requireArgumentCount(parts, 4);
                int idFrom = Integer.parseInt(parts[1]);
                int idTo = Integer.parseInt(parts[2]);
                float amount = Float.parseFloat(parts[3]);

                bankService.transfer(idFrom, idTo, amount);
                return "OK";
            }

            case "query": {
                requireArgumentCount(parts, 2);
                int id = Integer.parseInt(parts[1]);

                float balance = bankService.query(id);
                return String.valueOf(balance);
            }

            default:
                throw new Exception("Unknown method: " + method);
        }
    }

    private void requireArgumentCount(String[] parts, int expected) throws Exception {
        if (parts.length != expected) {
            throw new Exception(
                    "Invalid argument count for " + parts[0] +
                    ": expected " + expected + ", got " + parts.length
            );
        }
    }
}
