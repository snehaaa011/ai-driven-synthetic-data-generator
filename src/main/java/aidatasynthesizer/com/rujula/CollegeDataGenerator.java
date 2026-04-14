package aidatasynthesizer.com.rujula;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;

public class CollegeDataGenerator implements DataGenerator {

Random rand = new Random();
String[] names = {"Amit", "Sneha", "Rahul", "Priya", "Arjun"};

@Override
public String getName() {
    return "College";
}

@Override
public void generate(Connection conn, int rows) throws Exception {

    logStart();

    String sql = "INSERT INTO students(name, age, department) VALUES (?,?,?)";
    PreparedStatement ps = conn.prepareStatement(sql);

    for (int i = 0; i < rows; i++) {

        ps.setString(1, names[rand.nextInt(names.length)]);
        ps.setInt(2, 18 + rand.nextInt(5));
        ps.setString(3, "CSE");

        ps.executeUpdate();
    }

    logEnd();
}

}
