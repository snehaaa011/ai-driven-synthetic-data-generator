package aidatasynthesizer.com.rujula;

import org.springframework.stereotype.Service;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;

@Service
public class SchemaExtractorService {
    public String extractSchema(Connection conn){
        StringBuilder schema = new StringBuilder();
        try{
            DatabaseMetaData metaData = conn.getMetaData();
            ResultSet tables = metaData.getTables("ai_data_synthesizer",null,"%",
                    new String[]{"TABLE"});
            
            while(tables.next()){
                String table = tables.getString("TABLE_NAME");
                schema.append("Table: ").append(table).append("\n");

                ResultSet columns = metaData.getColumns(null,null,table,"%");

                while(columns.next()){

                    schema.append("  ")
                            .append(columns.getString("COLUMN_NAME"))
                            .append(" ")
                            .append(columns.getString("TYPE_NAME"))
                            .append("\n");
                }

                schema.append("\n");
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return schema.toString();
    }
}