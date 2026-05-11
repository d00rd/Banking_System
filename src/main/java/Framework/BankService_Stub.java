package Framework;

import RequestReply.Requestor;

import java.nio.charset.StandardCharsets;


public class BankService_Stub implements BankService {

    private final String host;
    private final int port;
    private final Requestor requestor;

    public BankService_Stub(String host, int port) {
        this.host = host;
        this.port = port;
        this.requestor = new Requestor("BankService_Stub");
    }

    @Override
    public void add(int id, float amount) throws Exception {
        String request = "add," + id + "," + amount;
        String response = send(request);
        checkOk(response);
    }

    @Override
    public void withdraw(int id, float amount) throws Exception {
        String request = "withdraw," + id + "," + amount;
        String response = send(request);
        checkOk(response);
    }

    @Override
    public void transfer(int idFrom, int idTo, float amount) throws Exception {
        String request = "transfer," + idFrom + "," + idTo + "," + amount;
        String response = send(request);
        checkOk(response);
    }

    @Override
    public float query(int id) throws Exception {
        String request = "query," + id;
        String response = send(request);

        if (response.startsWith("ERROR,")) {
            throw new Exception(response.substring("ERROR,".length()));
        }

        return Float.parseFloat(response);
    }

    private String send(String request) throws Exception {
        byte[] requestBytes = request.getBytes(StandardCharsets.UTF_8);

        byte[] responseBytes = requestor.sendRequestAndWaitResponse(host, port, requestBytes);

        if (responseBytes == null) {
            throw new Exception("No response from server");
        }

        return new String(responseBytes, StandardCharsets.UTF_8);
    }

    private void checkOk(String response) throws Exception {
        if (response.startsWith("ERROR,")) {
            throw new Exception(response.substring("ERROR,".length()));
        }

        if (!response.equals("OK")) {
            throw new Exception("Unexpected response: " + response);
        }
    }
}
