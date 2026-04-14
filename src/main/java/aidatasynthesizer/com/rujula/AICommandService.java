package aidatasynthesizer.com.rujula;

public class AICommandService {

private OllamaService ollama = new OllamaService();

public AICommand processUserRequest(String userPrompt) {

    String rawResponse = ollama.askAI(buildPrompt(userPrompt));

    System.out.println("RAW AI RESPONSE: " + rawResponse); 

    String dataset = detectDataset(userPrompt);

    String sql = extractSQL(rawResponse);

    return new AICommand(dataset, sql);
}

private String buildPrompt(String userPrompt) {

    return "Generate a valid MySQL SQL INSERT query.\n" +
           "Table: students(id, name, age, department)\n" +
           "Insert multiple rows.\n" +
           "Do NOT explain.\n" +
           "Do NOT use PostgreSQL syntax.\n" +
           "Only output SQL.\n\n" +
           userPrompt;
}

private String detectDataset(String prompt) {

    if (prompt == null) return "ecommerce";
    prompt = prompt.toLowerCase();

    if (prompt.contains("student")) return "college";
    if (prompt.contains("course")) return "college";

    if (prompt.contains("user") || prompt.contains("product")
            || prompt.contains("order")) return "ecommerce";

    return "ecommerce"; 
}

private String extractSQL(String response) {

    if (response == null) return "";

    response = response.replace("```sql", "")
                       .replace("```", "")
                       .trim();

    int insertIndex = response.toUpperCase().indexOf("INSERT");

    if (insertIndex != -1) {
        response = response.substring(insertIndex);
    }

    response = response.replaceAll("\\$\\d+", "NULL");

    int conflictIndex = response.toUpperCase().indexOf("ON CONFLICT");
    if (conflictIndex != -1) {
        response = response.substring(0, conflictIndex);
    }
    return response.trim();
}
}
