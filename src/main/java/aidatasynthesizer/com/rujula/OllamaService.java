package aidatasynthesizer.com.rujula;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class OllamaService {

  public String askAI(String prompt) {

try {
    URL url = new URL("http://localhost:11434/api/generate");
    HttpURLConnection conn = (HttpURLConnection) url.openConnection();

    conn.setRequestMethod("POST");
    conn.setRequestProperty("Content-Type", "application/json");
    conn.setDoOutput(true);

    String body = "{"
            + "\"model\":\"tinyllama\","
            + "\"prompt\":\"" + prompt.replace("\"", "'") + "\","
            + "\"stream\":false"
            + "}";

    OutputStream os = conn.getOutputStream();
    os.write(body.getBytes("UTF-8"));
    os.close();

    int status = conn.getResponseCode();

    BufferedReader br;

    if (status >= 400) {
        br = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
    } else {
        br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
    }

    StringBuilder result = new StringBuilder();
    String line;

    while ((line = br.readLine()) != null) {
        result.append(line);
    }

    br.close();

    String response = result.toString();

    System.out.println("RAW AI RESPONSE: " + response); 

    int start = response.indexOf("\"response\":\"");
    if (start != -1) {
        start += 12;
        int end = response.indexOf("\"", start);
        return response.substring(start, end);
    }

    return ""; 

} catch (Exception e) {
    e.printStackTrace();
    return ""; 
}
}
}



