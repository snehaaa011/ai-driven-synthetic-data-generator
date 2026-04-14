package aidatasynthesizer.com.rujula;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseService {

private Connection connection;

public boolean connect(String url,String username,String password){

try{

connection = DriverManager.getConnection(url,username,password);
return true;

}catch(Exception e){

e.printStackTrace();
return false;

}
}
public Connection getConnection(){
return connection;
}

}