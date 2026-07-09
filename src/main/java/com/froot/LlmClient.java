package com.froot;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class LlmClient {
    
    private final String apiUrl;
    private final HttpClient client;
    
    public LlmClient() throws Exception {
        String apiKey = ConfigLoader.getApiKey();
        this.apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + apiKey;
        this.client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    }
    
    public String sendPrompt(String promptText) throws Exception {
        /*here putting the wordlist in a packet as json form */
        String requestBody = """
            {
                "contents": [{
                    "parts": [{
                        "text": "%s"
                    }]
                }]
            }
            """.formatted(promptText.replace("\"", "\\\""));
        /*here puting our wordlist with jsonform(the llm know) in a url */
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(apiUrl))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(requestBody))
            .build();
        /*we use the api to contact the llm and gives him the request(json wordlist) with the help of client */
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() != 200) {
            throw new RuntimeException("API Error: " + response.statusCode() + " - " + response.body());
        }
        
        return response.body();
    } /*the reponse is lrr the llm answer ( as jsonform we need to wrap it later ) */


    /*The second party .. where we are going to extract the asnwr of the ai with the help of jsonparser(gson) */
    public PasswordRules analyzeText(String fileContent) throws Exception {
    
    String systemPrompt = """
        You are a password security analysis engine. 
        Analyze the following text about a person and extract password-related habits.
        Respond ONLY in valid JSON format with this exact structure:
        {
            "keywords": ["list", "of", "important", "words"],
            "dates": ["dates", "found"],
            "patterns": ["likely", "password", "patterns"],
            "substitutions": {"a": "@", "s": "$"}
        }
        No explanations. No markdown. Just raw JSON.
        
        Text to analyze:
        """ + fileContent;
    
    String rawResponse = sendPrompt(systemPrompt); /*using sendpromt method , we r getting as output the answer of the llm as json form */
    
    JsonObject outer = JsonParser.parseString(rawResponse).getAsJsonObject();/* trying to making the json text simple sith jsonparser(like tree) */
    String innerJson = outer
        .getAsJsonArray("candidates")
        .get(0).getAsJsonObject()
        .getAsJsonObject("content")
        .getAsJsonArray("parts")
        .get(0).getAsJsonObject()
        .get("text").getAsString();
    
    Gson gson = new Gson(); /*now we have the json text as a tree easy for gson to become an object at the end so tha java understand the text */
    return gson.fromJson(innerJson, PasswordRules.class);
}
}
/*

"Take the prompt text I was given. Wrap it safely into the JSON format Gemini expects. 
Build an HTTP POST request pointed at the Gemini API, with that JSON attached. Send it,
and wait for a response.
If the server says something other than 'OK', stop and throw a clear error explaining what went wrong. 
Otherwise, hand back the raw response text to whoever asked for it." 

*/