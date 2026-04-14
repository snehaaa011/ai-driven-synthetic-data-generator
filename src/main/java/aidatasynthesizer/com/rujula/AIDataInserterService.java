package aidatasynthesizer.com.rujula;
import org.springframework.stereotype.Service;
import java.sql.Connection;
import java.sql.PreparedStatement;
@Service
public class AIDataInserterService {
    public void insertUsers(Connection conn, int count) {

        try {

            String sql = "INSERT INTO users(name,email,age,city) VALUES(?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            for(int i=0;i<count;i++){

                ps.setString(1,"AI_User_"+i);
                ps.setString(2,"aiuser"+i+"@mail.com");
                ps.setInt(3,20 + (i % 30));
                ps.setString(4,"GeneratedCity");

                ps.addBatch();

                if(i % 500 == 0){
                    ps.executeBatch();
                }
            }

            ps.executeBatch();

            System.out.println("AI users inserted");

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}