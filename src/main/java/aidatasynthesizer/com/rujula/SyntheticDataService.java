package aidatasynthesizer.com.rujula;

import java.sql.*;
import java.util.*;

public class SyntheticDataService {

Random rand = new Random();

public void generateData(Connection conn, int rows, String userPrompt) throws Exception {

    String tableName = detectTable(conn, userPrompt);
    System.out.println("Selected table: " + tableName);

    insertIntoTable(conn, tableName, rows);
}

public String detectTable(Connection conn, String userPrompt) throws Exception {

    if (userPrompt == null) return "students";

    userPrompt = userPrompt.toLowerCase();

    DatabaseMetaData meta = conn.getMetaData();
    ResultSet tables = meta.getTables(conn.getCatalog(), null, "%", new String[]{"TABLE"});

    while (tables.next()) {

        String table = tables.getString("TABLE_NAME");

        if (table == null) continue;

        table = table.toLowerCase();

        if (userPrompt.contains(table)) return table;

        if (table.endsWith("s")) {
            String singular = table.substring(0, table.length() - 1);
            if (userPrompt.contains(singular)) return table;
        }
    }

    return "students";
}

public void insertIntoTable(Connection conn, String tableName, int rows) throws Exception {

    DatabaseMetaData meta = conn.getMetaData();
    ResultSet columns = meta.getColumns(conn.getCatalog(), null, tableName, null);

    List<String> columnNames = new ArrayList<>();
    List<Integer> columnTypes = new ArrayList<>();

    while (columns.next()) {

        String colName = columns.getString("COLUMN_NAME");

        if (colName.equalsIgnoreCase("id") || colName.equalsIgnoreCase("created_at"))
            continue;

        columnNames.add(colName);
        columnTypes.add(columns.getInt("DATA_TYPE"));
    }

    if (columnNames.isEmpty()) return;

    StringBuilder query = new StringBuilder("INSERT INTO " + tableName + " (");

    for (String col : columnNames) {
        query.append(col).append(",");
    }
    query.deleteCharAt(query.length() - 1);

    query.append(") VALUES (");

    for (int i = 0; i < columnNames.size(); i++) {
        query.append("?,");
    }
    query.deleteCharAt(query.length() - 1);
    query.append(")");

    System.out.println("Executing: " + query);

    PreparedStatement ps = conn.prepareStatement(query.toString());

    for (int i = 0; i < rows; i++) {

        for (int j = 0; j < columnNames.size(); j++) {

            String col = columnNames.get(j).toLowerCase();
            int type = columnTypes.get(j);

            if (col.equals("email")) {
                ps.setString(j + 1, generateEmail());
            }
            else if (col.equals("name")) {
                ps.setString(j + 1, generateName());
            }
            else if (col.equals("city")) {
                ps.setString(j + 1, generateCity());
            }
            else if (col.equals("age")) {
                ps.setInt(j + 1, 18 + rand.nextInt(40));
            }
            else if (col.equals("department")) {
                 ps.setString(j + 1, generateDepartment());
}
            else if (type == Types.INTEGER) {
                ps.setInt(j + 1, rand.nextInt(100));
            }
            else if (type == Types.DOUBLE || type == Types.FLOAT) {
                ps.setDouble(j + 1, rand.nextDouble() * 1000);
            }
            else {
                ps.setString(j + 1, "Value_" + rand.nextInt(1000));
            }
        }

        ps.executeUpdate();
    }

    System.out.println("Inserted into table: " + tableName);
}

private String generateName() {

    String vowels = "aeiou";
    String consonants = "bcdfghjklmnpqrstvwxyz";

    return capitalize(generateWord(consonants, vowels)) + " " +
           capitalize(generateWord(consonants, vowels));
}

private String generateWord(String c, String v) {

    String word = "";
    int length = 3 + rand.nextInt(5);

    for (int i = 0; i < length; i++) {
        if (i % 2 == 0)
            word += c.charAt(rand.nextInt(c.length()));
        else
            word += v.charAt(rand.nextInt(v.length()));
    }

    return word;
}

private String capitalize(String word) {
    return word.substring(0,1).toUpperCase() + word.substring(1);
}

private String generateCity() {
    String[] cities = {"Chennai","Mumbai","Delhi","Bangalore","Hyderabad"};
    return cities[rand.nextInt(cities.length)];
}

private String generateDepartment() {
    String[] dept = {"CSE","IT","ECE","EEE","MECH"};
    return dept[rand.nextInt(dept.length)];
    
}
private String generateEmail() {

    String[] names = {
        "rahul","anita","kiran","sneha","arjun",
        "priya","rohit","meena","vijay","divya"
    };

    String name = names[rand.nextInt(names.length)];

    String unique = UUID.randomUUID().toString().substring(0, 8); // short clean id

    return name + "_" + unique + "@gmail.com";
}

}
