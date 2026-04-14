package aidatasynthesizer.com.rujula;

import java.sql.Connection;

public interface DataGenerator {

String getName(); // dataset type name (for UI)

void generate(Connection conn, int rows) throws Exception;

default void logStart() {
    System.out.println("Starting data generation...");
}

default void logEnd() {
    System.out.println("Data generation completed.");
}

}
