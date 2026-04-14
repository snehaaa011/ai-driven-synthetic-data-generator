package aidatasynthesizer.com.rujula;

import java.util.List;

public class TableSchema {

    private String tableName;
    private List<ColumnSchema> columns;

    public TableSchema(String tableName, List<ColumnSchema> columns) {
        this.tableName = tableName;
        this.columns = columns;
    }

    public String getTableName() {
        return tableName;
    }

    public List<ColumnSchema> getColumns() {
        return columns;
    }
}