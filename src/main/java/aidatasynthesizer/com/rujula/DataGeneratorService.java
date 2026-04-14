package aidatasynthesizer.com.rujula;

import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class DataGeneratorService {

    private final Random random = new Random();

    private static final String[] cities = {
            "New York","London","Delhi","Tokyo","Paris",
            "Berlin","Sydney","Toronto","Dubai","Singapore"
    };

    public void generateHugeDataset(Connection conn, int userCount) {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.submit(() -> generateUsers(conn, userCount));
        executor.submit(() -> generateProducts(conn, userCount / 10));
        executor.submit(() -> generateOrders(conn, userCount, userCount / 10, userCount * 2));

        executor.shutdown();
    }

    public void generateUsers(Connection conn, int count) {

        try {

            String sql = "INSERT INTO users(name,email,age,city) VALUES(?,?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            for(int i=0;i<count;i++){

                ps.setString(1,"User"+i);
                ps.setString(2,"user"+i+"@mail.com");
                ps.setInt(3,18 + random.nextInt(40));
                ps.setString(4,cities[random.nextInt(cities.length)]);

                ps.addBatch();

                if(i % 1000 == 0){
                    ps.executeBatch();
                }
            }

            ps.executeBatch();
            System.out.println("Users generated");

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public void generateProducts(Connection conn, int count) {

        try {

            String sql = "INSERT INTO products(name,category,price) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            for(int i=0;i<count;i++){

                ps.setString(1,"Product"+i);
                ps.setString(2,"Electronics");
                ps.setDouble(3,50 + random.nextDouble()*500);

                ps.addBatch();

                if(i % 500 == 0){
                    ps.executeBatch();
                }
            }

            ps.executeBatch();
            System.out.println("Products generated");

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public void generateOrders(Connection conn, int users, int products, int orders) {

        try {

            String sql = "INSERT INTO orders(user_id,product_id,quantity,order_date) VALUES(?,?,?,NOW())";

            PreparedStatement ps = conn.prepareStatement(sql);

            for(int i=0;i<orders;i++){

                ps.setInt(1, random.nextInt(users)+1);
                ps.setInt(2, random.nextInt(products)+1);
                ps.setInt(3, random.nextInt(5)+1);

                ps.addBatch();

                if(i % 2000 == 0){
                    ps.executeBatch();
                }
            }

            ps.executeBatch();
            System.out.println("Orders generated");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}