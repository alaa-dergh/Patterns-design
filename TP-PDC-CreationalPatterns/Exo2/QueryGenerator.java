public interface QueryGenerator<T extends Request> {

    void select(String field);

    void from(String source);

    void where(String condition);

    T getResult();
}