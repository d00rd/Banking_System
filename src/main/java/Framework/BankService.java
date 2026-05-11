package Framework;

public interface BankService {
    void add(int id, float amount) throws Exception;
    void withdraw(int id, float amount) throws Exception;
    void transfer(int idFrom, int idTo, float amount) throws Exception;
    float query(int id) throws Exception;
}
