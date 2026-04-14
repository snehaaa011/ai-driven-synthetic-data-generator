package aidatasynthesizer.com.rujula;

import java.sql.*;
import java.util.*;

public class GenericDataGenerator {

    Random random = new Random();

    public void generate(Connection conn, List<TableSchema> tables, int rows) {

        try {

            for(TableSchema table : tables) {

                insertRows(conn, table, rows);

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    private void insertRows(Connection conn, TableSchema table, int rows) throws Exception {

        List<ColumnSchema> cols = table.getColumns();

        if(cols.isEmpty()) return;

        StringBuilder columns = new StringBuilder();
        StringBuilder values = new StringBuilder();

        for(ColumnSchema c : cols) {

            columns.append(c.getName()).append(",");
            values.append("?,");

        }

        columns.setLength(columns.length()-1);
        values.setLength(values.length()-1);

        String sql = "INSERT INTO " + table.getTableName() +
                " (" + columns + ") VALUES (" + values + ")";

        PreparedStatement ps = conn.prepareStatement(sql);

        for(int i=0;i<rows;i++) {

            for(int j=0;j<cols.size();j++) {

                ColumnSchema c = cols.get(j);

                ps.setObject(j+1, generateValue(c));

            }

            ps.executeUpdate();

        }

    }

    private Object generateValue(ColumnSchema c) {

        String type = c.getType().toLowerCase();

        if(type.contains("int"))
            return random.nextInt(100);

        if(type.contains("double") || type.contains("decimal"))
            return random.nextDouble()*1000;

        if(type.contains("date"))
            return new java.sql.Date(System.currentTimeMillis());

        if(type.contains("timestamp"))
            return new java.sql.Timestamp(System.currentTimeMillis());

        return randomString();

    }

    private String randomString() {

        String letters = "abcdefghijklmnopqrstuvwxyz";
        StringBuilder s = new StringBuilder();

        for(int i=0;i<8;i++)
            s.append(letters.charAt(random.nextInt(letters.length())));

        return s.toString();
    }
}