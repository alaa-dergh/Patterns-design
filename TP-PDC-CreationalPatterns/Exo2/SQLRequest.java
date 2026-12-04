public class SQLRequest implements Request {

    private String query;

    public SQLRequest(String query) {
        this.query = query;
    }

    @Override
    public String getQuery() {
        return query;
    }
}