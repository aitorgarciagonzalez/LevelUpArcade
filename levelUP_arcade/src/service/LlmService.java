package service;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class LlmService {

    private static final String API_URL = "https://openrouter.ai/api/v1/chat/completions";
    private static final String API_KEY = System.getenv("OPENROUTER_API_KEY");

    public String enviarPrompt(String prompt) throws IOException {

        URL url = new URL(API_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("HTTP-Referer", "http://localhost");
        conn.setRequestProperty("X-Title", "LevelUpArcade");
        conn.setDoOutput(true);

        String json = "{"
                + "\"model\": \"meta-llama/llama-3.1-8b-instruct\","
                + "\"messages\": ["
                + "    {\"role\": \"user\", \"content\": \"" + prompt.replace("\"", "\\\"") + "\"}"
                + "]"
                + "}";

        try (OutputStream os = conn.getOutputStream()) {
            os.write(json.getBytes());
        }

        int status = conn.getResponseCode();
        System.out.println("STATUS = " + status);

        if (status != 200) {
            BufferedReader err = new BufferedReader(new InputStreamReader(conn.getErrorStream()));
            StringBuilder errorResponse = new StringBuilder();
            String line;
            while ((line = err.readLine()) != null) {
                errorResponse.append(line);
            }
            System.out.println("ERROR BODY = " + errorResponse);
            throw new IOException("Error HTTP: " + status);
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            response.append(line);
        }

        br.close();

        String result = response.toString();
        int start = result.indexOf("\"content\":\"") + 11;
        int end = result.indexOf("\"", start);

        return result.substring(start, end);
    }
}

