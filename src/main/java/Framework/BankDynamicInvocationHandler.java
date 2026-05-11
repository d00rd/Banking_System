package Framework;

import RequestReply.Requestor;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;


public class BankDynamicInvocationHandler implements InvocationHandler {

    private final String host;
    private final int port;
    private final Requestor requestor;

    public BankDynamicInvocationHandler(String host, int port) {
        this.host = host;
        this.port = port;
        this.requestor = new Requestor("BankDynamicStub");
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, args);
        }

        String request = buildRequest(method.getName(), args);
        String response = send(request);

        if (response.startsWith("ERROR,")) {
            throw new Exception(response.substring("ERROR,".length()));
        }

        Class<?> returnType = method.getReturnType();

        if (returnType == void.class) {
            if (!response.equals("OK")) {
                throw new Exception("Unexpected response: " + response);
            }
            return null;
        }

        if (returnType == float.class || returnType == Float.class) {
            return Float.parseFloat(response);
        }

        if (returnType == int.class || returnType == Integer.class) {
            return Integer.parseInt(response);
        }

        if (returnType == String.class) {
            return response;
        }

        throw new RuntimeException("Unsupported return type: " + returnType);
    }

    private String buildRequest(String methodName, Object[] args) {
        StringBuilder builder = new StringBuilder(methodName);

        if (args != null) {
            for (Object arg : args) {
                builder.append(",").append(arg);
            }
        }

        return builder.toString();
    }

    private String send(String request) throws Exception {
        byte[] requestBytes = request.getBytes(StandardCharsets.UTF_8);
        byte[] responseBytes = requestor.sendRequestAndWaitResponse(host, port, requestBytes);

        if (responseBytes == null) {
            throw new Exception("No response from server");
        }

        return new String(responseBytes, StandardCharsets.UTF_8);
    }
}
