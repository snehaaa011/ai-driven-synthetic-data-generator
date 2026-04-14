package aidatasynthesizer.com.rujula;

public class AICommand {

private String dataset;
private String sql;

public AICommand(String dataset, String sql) {
    this.dataset = dataset;
    this.sql = sql;
}

public String getDataset() {
    return dataset;
}

public String getSql() {
    return sql;
}


}
