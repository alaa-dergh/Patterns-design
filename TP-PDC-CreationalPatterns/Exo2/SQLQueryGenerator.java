import java.util.ArrayList;
import java.util.List;

public class SQLQueryGenerator
        implements QueryGenerator<SQLRequest> {

    private List<String> fields = new ArrayList<>();
    private String source;
    private String condition;

    @Override
    public void select(String field) {
        fields.add(field);
    }

    @Override
    public void from(String source) {
        this.source = source;
    }

    @Override
    public void where(String condition) {
        this.condition = condition;
    }

    @Override
    public SQLRequest getResult() {

        String query = "SELECT " 
                + String.join(", ", fields)
                + " FROM " + source
                + " WHERE " + condition + ";";

        return new SQLRequest(query);
    }
}