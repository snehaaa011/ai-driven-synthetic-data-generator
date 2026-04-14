package aidatasynthesizer.com.rujula;

import java.sql.*;
import java.util.*;

public class SchemaService {

    public List<TableSchema> readSchema(Connection conn) {

        List<TableSchema> tables = new ArrayList<>();

        try {

            DatabaseMetaData meta = conn.getMetaData();

            ResultSet tableRs = meta.getTables(null,null,"%",new String[]{"TABLE"});

            while (tableRs.next()) {

                String tableName = tableRs.getString("TABLE_NAME");

                List<ColumnSchema> columns = new ArrayList<>();

                ResultSet colRs = meta.getColumns(null,null,tableName,"%");

                while (colRs.next()) {

                    String colName = colRs.getString("COLUMN_NAME");
                    String type = colRs.getString("TYPE_NAME");

                    if(!colName.equalsIgnoreCase("id")) {

                        columns.add(new ColumnSchema(colName,type));

                    }
                }

                tables.add(new TableSchema(tableName,columns));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return tables;
    }
}