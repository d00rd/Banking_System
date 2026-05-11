package Framework;

import java.lang.reflect.Proxy;

public class BankDynamicStubFactory {

    public static BankService create(String host, int port) {
        return (BankService) Proxy.newProxyInstance(
                BankService.class.getClassLoader(),
                new Class<?>[]{BankService.class},
                new BankDynamicInvocationHandler(host, port)
        );
    }
}
